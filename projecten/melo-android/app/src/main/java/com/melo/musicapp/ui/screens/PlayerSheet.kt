package com.melo.musicapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melo.musicapp.model.PlayerState
import com.melo.musicapp.model.SoundTrack
import com.melo.musicapp.ui.components.AbstractCover
import com.melo.musicapp.ui.components.MeloLogo
import com.melo.musicapp.ui.theme.*

@Composable
fun PlayerSheet(
    state: PlayerState,
    onPlayPause: () -> Unit,
    onSeek: (Int) -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onToggleLoop: () -> Unit,
    onToggleShuffle: () -> Unit,
    onExportSpotify: (SoundTrack) -> Unit,
    onOpenTrim: (SoundTrack) -> Unit,
    onClose: () -> Unit
) {
    val track = state.currentTrack ?: return

    val currentSec = state.currentPositionMs / 1000
    val durationSec = (state.durationMs / 1000).coerceAtLeast(1)
    val progress = (state.currentPositionMs.toFloat() / state.durationMs.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header: ⌄ on left, ~ melo on right (Exactly as Screen 4!)
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose) {
                Text("⌄", color = TextWhite, fontSize = 28.sp)
            }
            MeloLogo()
        }

        // Title and Subtitle Block (Left-aligned bold!)
        Column(
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp, bottom = 12.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = track.title,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = TextWhite,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "${track.author} · from Night drive",
                fontSize = 14.sp,
                color = TextGray,
                maxLines = 1
            )
        }

        // Center Cover Art: Eclipse / Solar ring orb (Screen 4)
        Box(
            modifier = Modifier
                .size(270.dp)
                .align(Alignment.CenterHorizontally)
                .clip(CircleShape),
            contentAlignment = Alignment.Center
        ) {
            AbstractCover(
                style = 1, // Eclipse solar ring
                modifier = Modifier.fillMaxSize()
            )
        }

        // Scrubber / Progress
        Column(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
            Slider(
                value = progress,
                onValueChange = { frac ->
                    onSeek((frac * state.durationMs).toInt())
                },
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = Color.White,
                    inactiveTrackColor = Color(0xFF2C2C2E)
                )
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "%d:%02d".format(currentSec / 60, currentSec % 60),
                    fontSize = 12.sp,
                    color = TextGray
                )
                Text(
                    text = "%d:%02d".format(durationSec / 60, durationSec % 60),
                    fontSize = 12.sp,
                    color = TextGray
                )
            }
        }

        // Main Controls Row (Shuffle, Prev, Big White Play Circle, Next, Loop)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onToggleShuffle) {
                Text(
                    text = "🔀",
                    fontSize = 20.sp,
                    color = if (state.isShuffle) Color.White else TextMuted
                )
            }

            IconButton(onClick = onPrevious) {
                Text("⏮", color = TextWhite, fontSize = 28.sp)
            }

            // Big White Circle Play/Pause Button
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable { onPlayPause() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (state.isPlaying) "⏸" else "▶",
                    color = PureBlack,
                    fontSize = 28.sp
                )
            }

            IconButton(onClick = onNext) {
                Text("⏭", color = TextWhite, fontSize = 28.sp)
            }

            IconButton(onClick = onToggleLoop) {
                Text(
                    text = "🔁",
                    fontSize = 20.sp,
                    color = if (state.isLooping) Color.White else TextMuted
                )
            }
        }

        // Bottom Action Bar: Heart, Spotify Sync, Trim, Options (Screen 4 bottom row)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { /* favorite */ }) {
                Text("♡", color = TextWhite, fontSize = 24.sp)
            }

            // Spotify Export Pill
            Surface(
                color = if (track.isExportedToSpotify) SpotifyGreen.copy(alpha = 0.2f) else SurfaceInput,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.clickable { onExportSpotify(track) }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (track.isExportedToSpotify) "✓ In Spotify" else "⬇ Spotify",
                        color = if (track.isExportedToSpotify) SpotifyGreen else TextWhite,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            IconButton(onClick = { onOpenTrim(track) }) {
                Text("✂", color = TextWhite, fontSize = 20.sp)
            }

            IconButton(onClick = { /* more options */ }) {
                Text("···", color = TextWhite, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
