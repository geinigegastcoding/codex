package com.melo.musicapp.ui.screens

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melo.musicapp.data.SoundRepository
import com.melo.musicapp.ui.components.MeloLogo
import com.melo.musicapp.ui.theme.*

@Composable
fun SettingsScreen(
    repository: SoundRepository,
    onClose: () -> Unit
) {
    val context = LocalContext.current
    val sounds by repository.sounds.collectAsState()
    val autoExportSpotify by repository.autoExportSpotify.collectAsState()
    val exportedCount = sounds.count { it.isExportedToSpotify }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MeloLogo()
            IconButton(onClick = onClose) {
                Text("✕", fontSize = 18.sp, color = TextWhite)
            }
        }

        Text(
            text = "Settings",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite,
            modifier = Modifier.padding(bottom = 20.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item {
                Surface(
                    color = SurfaceInput,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Spotify Local Files", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextWhite)
                            Text("$exportedCount / ${sounds.size} synced", color = SpotifyGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            "Export your TikTok sound loops into your device's Music folder with ID3 tags so Spotify plays them in 'Local Files'.",
                            color = TextGray,
                            fontSize = 13.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Auto-export new sounds", color = TextWhite, fontSize = 14.sp)
                            Switch(
                                checked = autoExportSpotify,
                                onCheckedChange = { repository.setAutoExportSpotify(it) },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = SpotifyGreen
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Button(
                            onClick = {
                                val count = repository.exportAllToSpotify()
                                Toast.makeText(context, "Exported $count sound(s) to Spotify!", Toast.LENGTH_SHORT).show()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = SpotifyGreen),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("⬇ Export All Sounds to Spotify", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            item {
                Surface(
                    color = SurfaceInput,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("Spotify Setup Guide", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = TextWhite)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("1. In Spotify tap your Profile (top left) → Settings and privacy.", color = TextGray, fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("2. Go to 'Apps and devices' → Turn ON 'Local audio files'.", color = TextGray, fontSize = 13.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("3. Open Your Library → 'Local Files' playlist. All Melo tracks appear with title, artist & album art!", color = TextGray, fontSize = 13.sp)

                        Spacer(modifier = Modifier.height(16.dp))

                        OutlinedButton(
                            onClick = {
                                val intent = context.packageManager.getLaunchIntentForPackage("com.spotify.music")
                                if (intent != null) context.startActivity(intent)
                                else Toast.makeText(context, "Spotify is not installed", Toast.LENGTH_SHORT).show()
                            },
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Open Spotify App", color = SpotifyGreen, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}
