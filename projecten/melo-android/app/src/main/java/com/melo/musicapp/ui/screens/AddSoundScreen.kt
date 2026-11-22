package com.melo.musicapp.ui.screens

import android.content.ClipboardManager
import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melo.musicapp.data.TikTokDownloader
import com.melo.musicapp.model.SoundTrack
import com.melo.musicapp.ui.components.AbstractCover
import com.melo.musicapp.ui.components.MeloLogo
import com.melo.musicapp.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun AddSoundScreen(
    recentSounds: List<SoundTrack>,
    onClose: () -> Unit,
    onSoundImported: (SoundTrack, Boolean) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var inputUrl by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var autoExportSpotify by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MeloLogo()
            IconButton(onClick = onClose) {
                Text("✕", fontSize = 18.sp, color = TextWhite)
            }
        }

        // Title: Add a sound (Screen 5)
        Text(
            text = "Add a sound",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        // Pill Input
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(SurfaceInput)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("🔗", fontSize = 14.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    OutlinedTextField(
                        value = inputUrl,
                        onValueChange = {
                            inputUrl = it
                            errorMessage = null
                        },
                        placeholder = { Text("Paste a TikTok link", color = TextGray, fontSize = 14.sp) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent,
                            focusedTextColor = TextWhite,
                            unfocusedTextColor = TextWhite,
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Text(
                    text = "Paste",
                    color = TextGray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clickable {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            val clip = clipboard.primaryClip?.getItemAt(0)?.text?.toString()
                            if (!clip.isNullOrBlank()) {
                                inputUrl = clip
                            }
                        }
                        .padding(start = 8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Main White Button: Import sound
        Button(
            onClick = {
                if (inputUrl.isBlank()) {
                    errorMessage = "Please paste a TikTok link"
                    return@Button
                }
                isLoading = true
                errorMessage = null
                scope.launch {
                    val result = withContext(Dispatchers.IO) {
                        TikTokDownloader.resolveAndDownload(context, inputUrl)
                    }
                    isLoading = false
                    if (result.isSuccess) {
                        onSoundImported(result.getOrThrow(), autoExportSpotify)
                    } else {
                        errorMessage = result.exceptionOrNull()?.message ?: "Extraction failed"
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(color = PureBlack, modifier = Modifier.size(20.dp))
            } else {
                Text(
                    text = "Import sound",
                    color = PureBlack,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }

        if (errorMessage != null) {
            Text(
                text = errorMessage!!,
                color = Color(0xFFEF4444),
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Secondary Import options
        Spacer(modifier = Modifier.height(20.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("📁", fontSize = 13.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Import from Files", color = TextWhite, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.width(24.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🖼", fontSize = 13.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Photos", color = TextWhite, fontSize = 13.sp, fontWeight = FontWeight.Medium)
            }
        }

        Text(
            text = "Use a link or a saved video file.",
            color = TextMuted,
            fontSize = 12.sp,
            modifier = Modifier.padding(top = 8.dp, bottom = 24.dp).align(Alignment.CenterHorizontally)
        )

        // Recent imports section
        Text(
            text = "Recent imports",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(recentSounds.take(5)) { sound ->
                val sec = (sound.durationMs / 1000).toInt()
                val minStr = "%d:%02d".format(sec / 60, sec % 60)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        AbstractCover(
                            style = sound.id.hashCode(),
                            modifier = Modifier.size(44.dp).clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(sound.title, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextWhite)
                            Text(minStr, fontSize = 12.sp, color = TextGray)
                        }
                    }
                    Text("›", fontSize = 22.sp, color = TextGray)
                }
            }
        }
    }
}
