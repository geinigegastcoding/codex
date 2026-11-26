package com.melo.musicapp.data

import android.content.Context
import com.melo.musicapp.model.SoundTrack
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import java.util.UUID

object TikTokDownloader {

    data class ExtractionResult(
        val title: String,
        val author: String,
        val coverUrl: String,
        val audioUrl: String,
        val durationSeconds: Int
    )

    fun resolveAndDownload(context: Context, inputUrl: String): Result<SoundTrack> = runCatching {
        val cleanUrl = extractUrl(inputUrl) ?: inputUrl.trim()
        val meta = fetchMetadata(cleanUrl)

        val soundId = UUID.randomUUID().toString().take(12)
        val soundsDir = File(context.filesDir, "sounds").apply { mkdirs() }
        val coversDir = File(context.filesDir, "covers").apply { mkdirs() }

        val audioFile = File(soundsDir, "$soundId.mp3")
        downloadFile(meta.audioUrl, audioFile)

        val coverFile = File(coversDir, "$soundId.jpg")
        if (meta.coverUrl.isNotBlank()) {
            runCatching { downloadFile(meta.coverUrl, coverFile) }
        }

        val durationMs = if (meta.durationSeconds > 0) meta.durationSeconds * 1000L else 30000L

        SoundTrack(
            id = soundId,
            title = meta.title.ifBlank { "TikTok Sound" },
            author = meta.author.ifBlank { "@tiktok" },
            coverUrl = if (coverFile.exists()) coverFile.absolutePath else meta.coverUrl,
            localAudioPath = audioFile.absolutePath,
            durationMs = durationMs,
            trimStartMs = 0L,
            trimEndMs = durationMs
        )
    }

    fun extractUrl(text: String): String? {
        val regex = Regex("https?://[\\w\\d:#@%/;$()~_?\\+-=\\\\\\.&]+")
        return regex.find(text)?.value
    }

    private fun fetchMetadata(url: String): ExtractionResult {
        // Try TikWM API first (fastest and cleanest direct MP3 resolver)
        val encoded = URLEncoder.encode(url, "UTF-8")
        val apiUrl = "https://www.tikwm.com/api/?url=$encoded&hd=1"

        val conn = (URL(apiUrl).openConnection() as HttpURLConnection).apply {
            requestMethod = "GET"
            connectTimeout = 15000
            readTimeout = 15000
            setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36")
        }

        val response = conn.inputStream.bufferedReader().use { it.readText() }
        val json = JSONObject(response)
        val code = json.optInt("code", -1)

        if (code == 0) {
            val data = json.getJSONObject("data")
            val music = data.optJSONObject("music_info")
            val authorObj = data.optJSONObject("author")

            val audioUrl = music?.optString("play").takeIf { !it.isNullOrBlank() }
                ?: data.optString("music").takeIf { it.isNotBlank() }
                ?: data.optString("play")

            val title = music?.optString("title").takeIf { !it.isNullOrBlank() }
                ?: data.optString("title").take(50).ifBlank { "TikTok Sound" }

            val author = authorObj?.optString("nickname").takeIf { !it.isNullOrBlank() }
                ?: authorObj?.optString("unique_id")
                ?: music?.optString("author")
                ?: "@tiktok"

            val cover = music?.optString("cover").takeIf { !it.isNullOrBlank() }
                ?: data.optString("cover")

            val duration = music?.optInt("duration", 0) ?: data.optInt("duration", 0)

            if (audioUrl.isNotBlank()) {
                return ExtractionResult(
                    title = title,
                    author = if (author.startsWith("@")) author else "@$author",
                    coverUrl = cover,
                    audioUrl = audioUrl,
                    durationSeconds = duration
                )
            }
        }

        throw IllegalStateException("Could not extract audio from link. Please ensure it is a valid public TikTok video.")
    }

    private fun downloadFile(urlStr: String, destination: File) {
        val url = URL(urlStr)
        val conn = (url.openConnection() as HttpURLConnection).apply {
            instanceFollowRedirects = true
            connectTimeout = 15000
            readTimeout = 20000
            setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 14)")
        }

        conn.inputStream.use { input ->
            FileOutputStream(destination).use { output ->
                input.copyTo(output)
            }
        }
    }
}
