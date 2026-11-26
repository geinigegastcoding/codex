package com.melo.musicapp.model

data class SoundTrack(
    val id: String,
    val title: String,
    val author: String,
    val coverUrl: String,
    val localAudioPath: String,
    val durationMs: Long = 0L,
    val trimStartMs: Long = 0L,
    val trimEndMs: Long = 0L,
    val isExportedToSpotify: Boolean = false,
    val spotifyExportPath: String? = null,
    val dateAdded: Long = System.currentTimeMillis()
) {
    val effectiveDurationMs: Long
        get() = if (trimEndMs > trimStartMs) trimEndMs - trimStartMs else durationMs
}

data class Playlist(
    val id: String,
    val name: String,
    val emoji: String = "🎵",
    val soundIds: List<String> = emptyList(),
    val dateCreated: Long = System.currentTimeMillis()
)

data class PlayerState(
    val currentTrack: SoundTrack? = null,
    val isPlaying: Boolean = false,
    val currentPositionMs: Int = 0,
    val durationMs: Int = 0,
    val isLooping: Boolean = true,
    val isShuffle: Boolean = false,
    val queue: List<SoundTrack> = emptyList()
)
