package com.melo.musicapp.data

import android.content.ContentValues
import android.content.Context
import android.media.MediaScannerConnection
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.melo.musicapp.model.SoundTrack
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream

object SpotifyExporter {

    /**
     * Exports the sound track to the Android public Music directory under 'Melo'.
     * Embeds ID3v2 metadata (Title, Artist, Album, Cover Art) directly into the MP3 stream,
     * then triggers MediaScanner so Spotify immediately picks it up with clean song names and covers.
     */
    fun exportToSpotify(context: Context, track: SoundTrack): Result<String> = runCatching {
        val originalFile = File(track.localAudioPath)
        require(originalFile.exists()) { "Source audio file does not exist" }

        val safeTitle = track.title.replace(Regex("[^a-zA-Z0-9._ -]"), "").take(40).ifBlank { "Melo_Track" }
        val safeAuthor = track.author.replace("@", "").replace(Regex("[^a-zA-Z0-9._ -]"), "").take(25).ifBlank { "TikTok" }
        val fileName = "$safeTitle - $safeAuthor.mp3"

        // Generate ID3v2.3 tagged MP3 bytes
        val taggedBytes = buildTaggedMp3Bytes(originalFile, track)

        val exportedPath: String

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val values = ContentValues().apply {
                put(MediaStore.Audio.Media.DISPLAY_NAME, fileName)
                put(MediaStore.Audio.Media.TITLE, track.title)
                put(MediaStore.Audio.Media.ARTIST, track.author)
                put(MediaStore.Audio.Media.ALBUM, "Melo TikTok Sounds")
                put(MediaStore.Audio.Media.MIME_TYPE, "audio/mpeg")
                put(MediaStore.Audio.Media.RELATIVE_PATH, "${Environment.DIRECTORY_MUSIC}/Melo")
                put(MediaStore.Audio.Media.IS_PENDING, 1)
            }

            val uri = context.contentResolver.insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, values)
                ?: throw IllegalStateException("Failed to create MediaStore entry")

            context.contentResolver.openOutputStream(uri)?.use { output ->
                output.write(taggedBytes)
            }

            values.clear()
            values.put(MediaStore.Audio.Media.IS_PENDING, 0)
            context.contentResolver.update(uri, values, null, null)

            exportedPath = "${Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC)}/Melo/$fileName"
        } else {
            val musicDir = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), "Melo")
            musicDir.mkdirs()
            val destFile = File(musicDir, fileName)

            FileOutputStream(destFile).use { output ->
                output.write(taggedBytes)
            }
            exportedPath = destFile.absolutePath
        }

        // Notify Android MediaStore so Spotify Local Files displays it instantly
        MediaScannerConnection.scanFile(
            context,
            arrayOf(exportedPath),
            arrayOf("audio/mpeg")
        ) { _, _ -> }

        exportedPath
    }

    /**
     * Builds standard ID3v2.3 header with Title (TIT2), Artist (TPE1), Album (TALB) and Cover (APIC).
     */
    private fun buildTaggedMp3Bytes(sourceFile: File, track: SoundTrack): ByteArray {
        val audioBytes = sourceFile.readBytes()

        // Strip existing ID3v2 header if present to avoid duplication
        var audioOffset = 0
        if (audioBytes.size > 10 && audioBytes[0] == 'I'.code.toByte() && audioBytes[1] == 'D'.code.toByte() && audioBytes[2] == '3'.code.toByte()) {
            val s1 = audioBytes[6].toInt() and 0x7F
            val s2 = audioBytes[7].toInt() and 0x7F
            val s3 = audioBytes[8].toInt() and 0x7F
            val s4 = audioBytes[9].toInt() and 0x7F
            val tagSize = (s1 shl 21) or (s2 shl 14) or (s3 shl 7) or s4
            audioOffset = 10 + tagSize
            if (audioOffset > audioBytes.size) audioOffset = 0
        }

        val framesStream = ByteArrayOutputStream()

        // TIT2 (Title)
        writeTextFrame(framesStream, "TIT2", track.title)
        // TPE1 (Artist)
        writeTextFrame(framesStream, "TPE1", track.author)
        // TALB (Album)
        writeTextFrame(framesStream, "TALB", "Melo TikTok Sounds")

        // APIC (Attached picture / Cover) if available
        val coverFile = File(track.coverUrl)
        if (coverFile.exists() && coverFile.length() < 1_000_000) {
            runCatching {
                val coverBytes = coverFile.readBytes()
                val apicData = ByteArrayOutputStream()
                apicData.write(0) // ISO-8859-1 encoding
                apicData.write("image/jpeg".toByteArray(Charsets.ISO_8859_1))
                apicData.write(0) // delimiter
                apicData.write(3) // 3 = Front cover
                apicData.write(0) // empty description delimiter
                apicData.write(coverBytes)

                val framePayload = apicData.toByteArray()
                writeFrameRaw(framesStream, "APIC", framePayload)
            }
        }

        val framesBytes = framesStream.toByteArray()
        val tagSize = framesBytes.size

        // Build 10-byte ID3v2.3 header
        val header = ByteArray(10)
        header[0] = 'I'.code.toByte()
        header[1] = 'D'.code.toByte()
        header[2] = '3'.code.toByte()
        header[3] = 3 // ID3v2.3
        header[4] = 0 // revision
        header[5] = 0 // flags
        // Synchsafe integer size (7 bits per byte)
        header[6] = ((tagSize shr 21) and 0x7F).toByte()
        header[7] = ((tagSize shr 14) and 0x7F).toByte()
        header[8] = ((tagSize shr 7) and 0x7F).toByte()
        header[9] = (tagSize and 0x7F).toByte()

        val output = ByteArrayOutputStream(10 + tagSize + (audioBytes.size - audioOffset))
        output.write(header)
        output.write(framesBytes)
        output.write(audioBytes, audioOffset, audioBytes.size - audioOffset)

        return output.toByteArray()
    }

    private fun writeTextFrame(out: ByteArrayOutputStream, frameId: String, text: String) {
        val textBytes = text.toByteArray(Charsets.UTF_8)
        val frameData = ByteArray(1 + textBytes.size)
        frameData[0] = 3 // UTF-8
        System.arraycopy(textBytes, 0, frameData, 1, textBytes.size)
        writeFrameRaw(out, frameId, frameData)
    }

    private fun writeFrameRaw(out: ByteArrayOutputStream, frameId: String, data: ByteArray) {
        out.write(frameId.toByteArray(Charsets.US_ASCII))
        val size = data.size
        out.write((size shr 24) and 0xFF)
        out.write((size shr 16) and 0xFF)
        out.write((size shr 8) and 0xFF)
        out.write(size and 0xFF)
        out.write(0)
        out.write(0)
        out.write(data)
    }
}
