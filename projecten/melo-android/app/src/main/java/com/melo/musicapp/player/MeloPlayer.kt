package com.melo.musicapp.player

import android.content.Context
import android.media.MediaPlayer
import com.melo.musicapp.model.PlayerState
import com.melo.musicapp.model.SoundTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.File

class MeloPlayer(private val context: Context) {

    private var mediaPlayer: MediaPlayer? = null
    private val scope = CoroutineScope(Dispatchers.Main)
    private var progressJob: Job? = null

    private val _state = MutableStateFlow(PlayerState())
    val state: StateFlow<PlayerState> = _state.asStateFlow()

    init {
        PlaybackService.activePlayer = this
    }

    fun playTrack(track: SoundTrack, queue: List<SoundTrack> = emptyList()) {
        val file = File(track.localAudioPath)
        if (!file.exists()) return

        stopInternal()

        try {
            mediaPlayer = MediaPlayer().apply {
                setDataSource(track.localAudioPath)
                prepare()
                val startPos = track.trimStartMs.toInt().coerceAtLeast(0)
                if (startPos > 0) seekTo(startPos)
                start()
            }

            _state.value = _state.value.copy(
                currentTrack = track,
                isPlaying = true,
                currentPositionMs = track.trimStartMs.toInt(),
                durationMs = track.durationMs.toInt(),
                queue = if (queue.isNotEmpty()) queue else listOf(track)
            )

            PlaybackService.startService(context, track, isPlaying = true)
            startProgressWatcher()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun togglePlayPause() {
        val player = mediaPlayer ?: return
        if (player.isPlaying) {
            player.pause()
            _state.value = _state.value.copy(isPlaying = false)
            _state.value.currentTrack?.let {
                PlaybackService.startService(context, it, isPlaying = false)
            }
        } else {
            player.start()
            _state.value = _state.value.copy(isPlaying = true)
            _state.value.currentTrack?.let {
                PlaybackService.startService(context, it, isPlaying = true)
            }
        }
    }

    fun seekTo(ms: Int) {
        mediaPlayer?.seekTo(ms)
        _state.value = _state.value.copy(currentPositionMs = ms)
    }

    fun toggleLoop() {
        _state.value = _state.value.copy(isLooping = !_state.value.isLooping)
    }

    fun toggleShuffle() {
        _state.value = _state.value.copy(isShuffle = !_state.value.isShuffle)
    }

    fun playNext() {
        val currentQueue = _state.value.queue
        if (currentQueue.isEmpty()) return
        val current = _state.value.currentTrack
        val currentIndex = currentQueue.indexOfFirst { it.id == current?.id }

        val nextIndex = if (_state.value.isShuffle && currentQueue.size > 1) {
            (0 until currentQueue.size).filter { it != currentIndex }.random()
        } else {
            (currentIndex + 1) % currentQueue.size
        }
        playTrack(currentQueue[nextIndex], currentQueue)
    }

    fun playPrevious() {
        val currentQueue = _state.value.queue
        if (currentQueue.isEmpty()) return
        val current = _state.value.currentTrack
        val currentIndex = currentQueue.indexOfFirst { it.id == current?.id }
        val prevIndex = if (currentIndex <= 0) currentQueue.size - 1 else currentIndex - 1
        playTrack(currentQueue[prevIndex], currentQueue)
    }

    private fun startProgressWatcher() {
        progressJob?.cancel()
        progressJob = scope.launch {
            while (isActive) {
                val player = mediaPlayer
                val track = _state.value.currentTrack

                if (player != null && player.isPlaying && track != null) {
                    val currentPos = player.currentPosition
                    val endBound = if (track.trimEndMs > track.trimStartMs) track.trimEndMs.toInt() else player.duration
                    val startBound = track.trimStartMs.toInt()

                    // Auto-loop when reaching end bound
                    if (currentPos >= endBound) {
                        if (_state.value.isLooping) {
                            player.seekTo(startBound)
                        } else {
                            playNext()
                        }
                    } else {
                        _state.value = _state.value.copy(
                            currentPositionMs = currentPos,
                            durationMs = player.duration
                        )
                    }
                }
                delay(100)
            }
        }
    }

    fun stop() {
        stopInternal()
        _state.value = _state.value.copy(isPlaying = false)
        PlaybackService.stopService(context)
    }

    private fun stopInternal() {
        progressJob?.cancel()
        runCatching {
            mediaPlayer?.stop()
            mediaPlayer?.release()
        }
        mediaPlayer = null
    }

    fun release() {
        stop()
        _state.value = PlayerState()
    }
}
