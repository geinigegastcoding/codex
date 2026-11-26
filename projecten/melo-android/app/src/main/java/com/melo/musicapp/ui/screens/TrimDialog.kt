package com.melo.musicapp.ui.screens

import android.media.MediaPlayer
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.melo.musicapp.model.SoundTrack
import com.melo.musicapp.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import java.io.File

@Composable
fun TrimDialog(
    track: SoundTrack,
    onDismiss: () -> Unit,
    onSaveTrim: (startMs: Long, endMs: Long) -> Unit
) {
    val durationSec = (track.durationMs / 1000f).coerceAtLeast(1f)
    var startSec by remember { mutableStateOf((track.trimStartMs / 1000f).coerceIn(0f, durationSec)) }
    var endSec by remember {
        mutableStateOf(
            if (track.trimEndMs > track.trimStartMs) (track.trimEndMs / 1000f).coerceIn(0f, durationSec) else durationSec
        )
    }

    var isPreviewPlaying by remember { mutableStateOf(false) }
    var previewPlayer by remember { mutableStateOf<MediaPlayer?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            previewPlayer?.release()
            previewPlayer = null
        }
    }

    LaunchedEffect(isPreviewPlaying, startSec, endSec) {
        if (!isPreviewPlaying) return@LaunchedEffect
        val file = File(track.localAudioPath)
        if (!file.exists()) return@LaunchedEffect

        val player = MediaPlayer().apply {
            setDataSource(track.localAudioPath)
            prepare()
            seekTo((startSec * 1000).toInt())
            start()
        }
        previewPlayer = player

        while (isActive && isPreviewPlaying) {
            val curr = player.currentPosition
            if (curr >= (endSec * 1000).toInt()) {
                player.seekTo((startSec * 1000).toInt())
            }
            delay(50)
        }
    }

    Dialog(onDismissRequest = {
        previewPlayer?.release()
        onDismiss()
    }) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = SurfaceDark,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Trim Audio & Clean Tail",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = track.title,
                    fontSize = 13.sp,
                    color = AccentVioletLight,
                    maxLines = 1,
                    modifier = Modifier.padding(top = 2.dp, bottom = 16.dp)
                )

                // Time indicators
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Start: ${"%.1f".format(startSec)}s", color = TextSecondary, fontSize = 13.sp)
                    Text("Loop Duration: ${"%.1f".format((endSec - startSec).coerceAtLeast(0f))}s", color = AccentViolet, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text("End: ${"%.1f".format(endSec)}s", color = TextSecondary, fontSize = 13.sp)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text("Start Point (cut intro/speech):", color = TextMuted, fontSize = 11.sp, modifier = Modifier.fillMaxWidth())
                Slider(
                    value = startSec,
                    onValueChange = {
                        startSec = it.coerceAtMost(endSec - 0.5f)
                    },
                    valueRange = 0f..durationSec,
                    colors = SliderDefaults.colors(
                        thumbColor = AccentViolet,
                        activeTrackColor = AccentViolet
                    )
                )

                Text("End Point (cut dead air/tail):", color = TextMuted, fontSize = 11.sp, modifier = Modifier.fillMaxWidth())
                Slider(
                    value = endSec,
                    onValueChange = {
                        endSec = it.coerceAtLeast(startSec + 0.5f)
                    },
                    valueRange = 0f..durationSec,
                    colors = SliderDefaults.colors(
                        thumbColor = AccentViolet,
                        activeTrackColor = AccentViolet
                    )
                )

                // Preview loop button
                Button(
                    onClick = {
                        if (isPreviewPlaying) {
                            previewPlayer?.release()
                            previewPlayer = null
                            isPreviewPlaying = false
                        } else {
                            isPreviewPlaying = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isPreviewPlaying) SpotifyGreen else SurfaceVariantDark
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
                ) {
                    Text(
                        text = if (isPreviewPlaying) "⏹ Stop Loop Preview" else "▶ Test Seamless Loop",
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            previewPlayer?.release()
                            onDismiss()
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Cancel", color = TextSecondary)
                    }

                    Button(
                        onClick = {
                            previewPlayer?.release()
                            onSaveTrim((startSec * 1000).toLong(), (endSec * 1000).toLong())
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentViolet)
                    ) {
                        Text("Save Trim", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
