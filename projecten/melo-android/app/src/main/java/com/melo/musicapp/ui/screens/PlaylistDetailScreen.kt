package com.melo.musicapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import com.melo.musicapp.model.Playlist
import com.melo.musicapp.model.SoundTrack
import com.melo.musicapp.ui.components.AbstractCover
import com.melo.musicapp.ui.components.MeloLogo
import com.melo.musicapp.ui.theme.*

@Composable
fun PlaylistDetailScreen(
    playlist: Playlist,
    sounds: List<SoundTrack>,
    onBack: () -> Unit,
    onPlayTrack: (SoundTrack, List<SoundTrack>) -> Unit,
    onPlayAll: (List<SoundTrack>) -> Unit,
    onTrackOptions: (SoundTrack) -> Unit
) {
    val plSounds = sounds.filter { playlist.soundIds.contains(it.id) }
    val totalSec = plSounds.sumOf { it.durationMs / 1000 }
    val totalMin = (totalSec / 60).coerceAtLeast(1)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable { onBack() }
            ) {
                Text("‹", fontSize = 28.sp, color = TextWhite, fontWeight = FontWeight.Light)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = playlist.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )
            }
            MeloLogo()
        }

        // Header Card (Exactly as Screen 3!)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AbstractCover(
                style = 2, // Perspective grid road
                modifier = Modifier
                    .size(110.dp)
                    .clip(RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.width(20.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "${plSounds.size} sounds",
                    fontSize = 14.sp,
                    color = TextGray
                )
                Text(
                    text = "$totalMin min",
                    fontSize = 14.sp,
                    color = TextGray
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = { if (plSounds.isNotEmpty()) onPlayAll(plSounds) },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 6.dp)
                ) {
                    Text("▶", color = PureBlack, fontSize = 12.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        "Play",
                        color = PureBlack,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tracks List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(plSounds) { sound ->
                val sec = (sound.durationMs / 1000).toInt()
                val minStr = "%d:%02d".format(sec / 60, sec % 60)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPlayTrack(sound, plSounds) }
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AbstractCover(
                        style = sound.id.hashCode(),
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = sound.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextWhite
                        )
                        Text(
                            text = minStr,
                            fontSize = 12.sp,
                            color = TextGray
                        )
                    }

                    IconButton(onClick = { onTrackOptions(sound) }) {
                        Text("···", color = TextGray, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
