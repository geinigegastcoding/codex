package com.melo.musicapp.data

import android.content.Context
import com.melo.musicapp.model.Playlist
import com.melo.musicapp.model.SoundTrack
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream

class SoundRepository(private val context: Context) {

    private val storageFile = File(context.filesDir, "melo_library.json")

    private val _sounds = MutableStateFlow<List<SoundTrack>>(emptyList())
    val sounds: StateFlow<List<SoundTrack>> = _sounds.asStateFlow()

    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    val playlists: StateFlow<List<Playlist>> = _playlists.asStateFlow()

    private val _autoExportSpotify = MutableStateFlow(true)
    val autoExportSpotify: StateFlow<Boolean> = _autoExportSpotify.asStateFlow()

    init {
        loadData()
        if (_sounds.value.isEmpty()) {
            seedSampleSounds()
        }
    }

    fun setAutoExportSpotify(enabled: Boolean) {
        _autoExportSpotify.value = enabled
        saveData()
    }

    fun addSound(track: SoundTrack) {
        val current = _sounds.value.toMutableList()
        current.add(0, track)
        _sounds.value = current
        saveData()

        if (_autoExportSpotify.value && !track.isExportedToSpotify) {
            exportTrackToSpotify(track.id)
        }
    }

    fun updateSound(track: SoundTrack) {
        val current = _sounds.value.toMutableList()
        val index = current.indexOfFirst { it.id == track.id }
        if (index != -1) {
            current[index] = track
            _sounds.value = current
            saveData()
        }
    }

    fun deleteSound(soundId: String) {
        val current = _sounds.value.toMutableList()
        val track = current.firstOrNull { it.id == soundId }
        current.removeAll { it.id == soundId }
        _sounds.value = current

        val updatedPlaylists = _playlists.value.map { pl ->
            pl.copy(soundIds = pl.soundIds.filter { it != soundId })
        }
        _playlists.value = updatedPlaylists

        track?.let {
            runCatching { File(it.localAudioPath).delete() }
        }

        saveData()
    }

    fun createPlaylist(name: String, emoji: String = "🎵"): Playlist {
        val newPl = Playlist(
            id = java.util.UUID.randomUUID().toString().take(8),
            name = name,
            emoji = emoji
        )
        val current = _playlists.value.toMutableList()
        current.add(newPl)
        _playlists.value = current
        saveData()
        return newPl
    }

    fun toggleSoundInPlaylist(playlistId: String, soundId: String) {
        val current = _playlists.value.toMutableList()
        val index = current.indexOfFirst { it.id == playlistId }
        if (index != -1) {
            val pl = current[index]
            val updatedSounds = if (pl.soundIds.contains(soundId)) {
                pl.soundIds - soundId
            } else {
                pl.soundIds + soundId
            }
            current[index] = pl.copy(soundIds = updatedSounds)
            _playlists.value = current
            saveData()
        }
    }

    fun deletePlaylist(playlistId: String) {
        val current = _playlists.value.toMutableList()
        current.removeAll { it.id == playlistId }
        _playlists.value = current
        saveData()
    }

    fun exportTrackToSpotify(soundId: String): Boolean {
        val track = _sounds.value.firstOrNull { it.id == soundId } ?: return false
        val result = SpotifyExporter.exportToSpotify(context, track)
        return if (result.isSuccess) {
            updateSound(track.copy(isExportedToSpotify = true, spotifyExportPath = result.getOrNull()))
            true
        } else {
            false
        }
    }

    fun exportAllToSpotify(): Int {
        var count = 0
        _sounds.value.forEach { sound ->
            if (!sound.isExportedToSpotify) {
                if (exportTrackToSpotify(sound.id)) count++
            }
        }
        return count
    }

    private fun loadData() {
        if (!storageFile.exists()) return
        runCatching {
            val content = storageFile.readText()
            val root = JSONObject(content)

            _autoExportSpotify.value = root.optBoolean("autoExportSpotify", true)

            val soundsArray = root.optJSONArray("sounds") ?: JSONArray()
            val soundsList = mutableListOf<SoundTrack>()
            for (i in 0 until soundsArray.length()) {
                val obj = soundsArray.getJSONObject(i)
                soundsList.add(
                    SoundTrack(
                        id = obj.getString("id"),
                        title = obj.getString("title"),
                        author = obj.getString("author"),
                        coverUrl = obj.getString("coverUrl"),
                        localAudioPath = obj.getString("localAudioPath"),
                        durationMs = obj.optLong("durationMs", 0L),
                        trimStartMs = obj.optLong("trimStartMs", 0L),
                        trimEndMs = obj.optLong("trimEndMs", 0L),
                        isExportedToSpotify = obj.optBoolean("isExportedToSpotify", false),
                        spotifyExportPath = if (obj.has("spotifyExportPath") && !obj.isNull("spotifyExportPath")) obj.getString("spotifyExportPath") else null,
                        dateAdded = obj.optLong("dateAdded", System.currentTimeMillis())
                    )
                )
            }
            _sounds.value = soundsList

            val playlistsArray = root.optJSONArray("playlists") ?: JSONArray()
            val playlistsList = mutableListOf<Playlist>()
            for (i in 0 until playlistsArray.length()) {
                val obj = playlistsArray.getJSONObject(i)
                val idsArray = obj.optJSONArray("soundIds") ?: JSONArray()
                val ids = (0 until idsArray.length()).map { idsArray.getString(it) }
                playlistsList.add(
                    Playlist(
                        id = obj.getString("id"),
                        name = obj.getString("name"),
                        emoji = obj.optString("emoji", "🎵"),
                        soundIds = ids,
                        dateCreated = obj.optLong("dateCreated", System.currentTimeMillis())
                    )
                )
            }
            _playlists.value = playlistsList
        }
    }

    private fun saveData() {
        runCatching {
            val root = JSONObject()
            root.put("autoExportSpotify", _autoExportSpotify.value)

            val soundsArray = JSONArray()
            _sounds.value.forEach { sound ->
                val obj = JSONObject().apply {
                    put("id", sound.id)
                    put("title", sound.title)
                    put("author", sound.author)
                    put("coverUrl", sound.coverUrl)
                    put("localAudioPath", sound.localAudioPath)
                    put("durationMs", sound.durationMs)
                    put("trimStartMs", sound.trimStartMs)
                    put("trimEndMs", sound.trimEndMs)
                    put("isExportedToSpotify", sound.isExportedToSpotify)
                    put("spotifyExportPath", sound.spotifyExportPath)
                    put("dateAdded", sound.dateAdded)
                }
                soundsArray.put(obj)
            }
            root.put("sounds", soundsArray)

            val playlistsArray = JSONArray()
            _playlists.value.forEach { pl ->
                val obj = JSONObject().apply {
                    put("id", pl.id)
                    put("name", pl.name)
                    put("emoji", pl.emoji)
                    put("soundIds", JSONArray(pl.soundIds))
                    put("dateCreated", pl.dateCreated)
                }
                playlistsArray.put(obj)
            }
            root.put("playlists", playlistsArray)

            storageFile.writeText(root.toString(2))
        }
    }

    fun seedSampleSounds() {
        val soundsDir = File(context.filesDir, "sounds").apply { mkdirs() }
        val sampleAudio = File(soundsDir, "melo_sample.mp3")
        generateSineWavAsMp3(sampleAudio, 440, 30)

        val seededSounds = listOf(
            SoundTrack(
                id = "sound-1",
                title = "midnight run",
                author = "night drive",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 221000L,
                trimStartMs = 0L,
                trimEndMs = 221000L
            ),
            SoundTrack(
                id = "sound-2",
                title = "after hours",
                author = "slowed + reverb",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 252000L,
                trimStartMs = 0L,
                trimEndMs = 252000L
            ),
            SoundTrack(
                id = "sound-3",
                title = "pressure",
                author = "gym edit",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 187000L,
                trimStartMs = 0L,
                trimEndMs = 187000L
            ),
            SoundTrack(
                id = "sound-4",
                title = "tidal",
                author = "lofi loop",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 164000L,
                trimStartMs = 0L,
                trimEndMs = 164000L
            ),
            SoundTrack(
                id = "sound-5",
                title = "heavy clouds",
                author = "slowed",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 218000L,
                trimStartMs = 0L,
                trimEndMs = 218000L
            ),
            SoundTrack(
                id = "sound-6",
                title = "echo chamber",
                author = "phonk",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 176000L,
                trimStartMs = 0L,
                trimEndMs = 176000L
            ),
            SoundTrack(
                id = "sound-7",
                title = "static bloom",
                author = "bass boosted",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 169000L,
                trimStartMs = 0L,
                trimEndMs = 169000L
            ),
            SoundTrack(
                id = "sound-8",
                title = "golden hour",
                author = "acoustic loop",
                coverUrl = "",
                localAudioPath = sampleAudio.absolutePath,
                durationMs = 203000L,
                trimStartMs = 0L,
                trimEndMs = 203000L
            )
        )
        _sounds.value = seededSounds

        _playlists.value = listOf(
            Playlist("pl-1", "Gym edits", "💪", listOf("sound-3", "sound-1", "sound-7", "sound-5")),
            Playlist("pl-2", "Night drive", "🚗", listOf("sound-1", "sound-2", "sound-8")),
            Playlist("pl-3", "Slowed", "🌙", listOf("sound-2", "sound-5", "sound-4")),
            Playlist("pl-4", "Phonk", "⚡", listOf("sound-6", "sound-3", "sound-7")),
            Playlist("pl-5", "Study", "🎧", listOf("sound-4", "sound-5", "sound-1"))
        )
        saveData()
    }

    private fun generateSineWavAsMp3(destination: File, freqHz: Int, seconds: Int) {
        if (destination.exists()) return
        runCatching {
            val sampleRate = 44100
            val numSamples = seconds * sampleRate
            val pcmData = ByteArray(numSamples * 2)

            for (i in 0 until numSamples) {
                val angle = 2.0 * Math.PI * i / (sampleRate.toDouble() / freqHz)
                val sample = (Math.sin(angle) * 16383.0).toInt().toShort()
                pcmData[i * 2] = (sample.toInt() and 0xFF).toByte()
                pcmData[i * 2 + 1] = ((sample.toInt() shr 8) and 0xFF).toByte()
            }

            FileOutputStream(destination).use { fos ->
                val totalDataLen = pcmData.size + 36
                val byteRate = sampleRate * 2

                val header = byteArrayOf(
                    'R'.code.toByte(), 'I'.code.toByte(), 'F'.code.toByte(), 'F'.code.toByte(),
                    (totalDataLen and 0xff).toByte(), ((totalDataLen shr 8) and 0xff).toByte(),
                    ((totalDataLen shr 16) and 0xff).toByte(), ((totalDataLen shr 24) and 0xff).toByte(),
                    'W'.code.toByte(), 'A'.code.toByte(), 'V'.code.toByte(), 'E'.code.toByte(),
                    'f'.code.toByte(), 'm'.code.toByte(), 't'.code.toByte(), ' '.code.toByte(),
                    16, 0, 0, 0,
                    1, 0,
                    1, 0,
                    (sampleRate and 0xff).toByte(), ((sampleRate shr 8) and 0xff).toByte(),
                    ((sampleRate shr 16) and 0xff).toByte(), ((sampleRate shr 24) and 0xff).toByte(),
                    (byteRate and 0xff).toByte(), ((byteRate shr 8) and 0xff).toByte(),
                    ((byteRate shr 16) and 0xff).toByte(), ((byteRate shr 24) and 0xff).toByte(),
                    2, 0,
                    16, 0,
                    'd'.code.toByte(), 'a'.code.toByte(), 't'.code.toByte(), 'a'.code.toByte(),
                    (pcmData.size and 0xff).toByte(), ((pcmData.size shr 8) and 0xff).toByte(),
                    ((pcmData.size shr 16) and 0xff).toByte(), ((pcmData.size shr 24) and 0xff).toByte()
                )
                fos.write(header)
                fos.write(pcmData)
            }
        }
    }
}
