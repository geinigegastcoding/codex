package com.melo.musicapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import com.melo.musicapp.data.SoundRepository
import com.melo.musicapp.model.Playlist
import com.melo.musicapp.model.SoundTrack
import com.melo.musicapp.player.MeloPlayer
import com.melo.musicapp.ui.components.AbstractCover
import com.melo.musicapp.ui.components.MeloLogo
import com.melo.musicapp.ui.theme.*

@Composable
fun HomeScreen(
    repository: SoundRepository,
    player: MeloPlayer,
    pendingShareUrl: String? = null
) {
    val context = LocalContext.current
    val sounds by repository.sounds.collectAsState()
    val playlists by repository.playlists.collectAsState()
    val playerState by player.state.collectAsState()

    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Playlists, 1 = Saved
    var searchQuery by remember { mutableStateOf("") }
    var showAddSoundScreen by remember { mutableStateOf(pendingShareUrl != null) }
    var showSettingsScreen by remember { mutableStateOf(false) }
    var selectedPlaylist by remember { mutableStateOf<Playlist?>(null) }
    var trimTrackTarget by remember { mutableStateOf<SoundTrack?>(null) }
    var showPlayerSheet by remember { mutableStateOf(false) }
    var trackForOptions by remember { mutableStateOf<SoundTrack?>(null) }
    var showNewPlaylistDialog by remember { mutableStateOf(false) }

    val filteredSounds = remember(sounds, searchQuery) {
        if (searchQuery.isBlank()) sounds else {
            sounds.filter {
                it.title.contains(searchQuery, ignoreCase = true) ||
                it.author.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .padding(bottom = if (playerState.currentTrack != null) 68.dp else 0.dp)
        ) {
            // Header: ~ melo on left, [+] and [⚙] on right (Screens 1 & 2)
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                MeloLogo()

                Row(verticalAlignment = Alignment.CenterVertically) {
                    // [+] Add sound button
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { showAddSoundScreen = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("⊞", color = TextWhite, fontSize = 22.sp)
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // [⚙] Settings button
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { showSettingsScreen = true },
                        contentAlignment = Alignment.Center
                    ) {
                        Text("⚙", color = TextWhite, fontSize = 20.sp)
                    }
                }
            }

            // Title: Library
            Text(
                text = "Library",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = TextWhite,
                modifier = Modifier.padding(bottom = 14.dp)
            )

            // Pill Segmented Control: [ Playlists | Saved ] (Screens 1 & 2)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(38.dp)
                    .clip(RoundedCornerShape(19.dp))
                    .background(SurfaceInput)
                    .padding(3.dp)
            ) {
                Row(modifier = Modifier.fillMaxSize()) {
                    // Playlists tab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (selectedTab == 0) Color.White else Color.Transparent)
                            .clickable { selectedTab = 0 },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Playlists",
                            color = if (selectedTab == 0) PureBlack else TextWhite,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Saved tab
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (selectedTab == 1) Color.White else Color.Transparent)
                            .clickable { selectedTab = 1 },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Saved",
                            color = if (selectedTab == 1) PureBlack else TextWhite,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // TAB 0: PLAYLISTS (Screen 1)
            if (selectedTab == 0) {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    // Item 1: + New playlist
                    item {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { showNewPlaylistDialog = true }
                                .padding(vertical = 4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(SurfaceInput),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("+", color = TextWhite, fontSize = 24.sp, fontWeight = FontWeight.Medium)
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = "New playlist",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = TextWhite
                            )
                        }
                    }

                    // Playlist items
                    items(playlists) { pl ->
                        val count = pl.soundIds.size
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedPlaylist = pl }
                                .padding(vertical = 4.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AbstractCover(
                                    style = pl.name.hashCode(),
                                    modifier = Modifier
                                        .size(52.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text(
                                        text = pl.name,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = TextWhite
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "$count sounds",
                                        fontSize = 13.sp,
                                        color = TextGray
                                    )
                                }
                            }
                            Text("›", fontSize = 24.sp, color = TextGray)
                        }
                    }
                }
            } else {
                // TAB 1: SAVED (Screen 2)
                Column(modifier = Modifier.fillMaxSize()) {
                    // Search bar: Q Search sounds
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(SurfaceInput)
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🔍", fontSize = 13.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            OutlinedTextField(
                                value = searchQuery,
                                onValueChange = { searchQuery = it },
                                placeholder = { Text("Search sounds", color = TextGray, fontSize = 14.sp) },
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
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Row: ♡ Favorites
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        Text("♡", color = TextWhite, fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Favorites", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = TextWhite)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Saved tracks list (Screen 2)
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(filteredSounds) { sound ->
                            val sec = (sound.durationMs / 1000).toInt()
                            val durationFormatted = "%d:%02d".format(sec / 60, sec % 60)

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        player.playTrack(sound, filteredSounds)
                                        showPlayerSheet = true
                                    }
                                    .padding(vertical = 4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    AbstractCover(
                                        style = sound.id.hashCode(),
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                    )
                                    Spacer(modifier = Modifier.width(14.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = sound.title,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = TextWhite,
                                            maxLines = 1
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "${sound.author} · $durationFormatted",
                                            fontSize = 12.sp,
                                            color = TextGray,
                                            maxLines = 1
                                        )
                                    }
                                }

                                IconButton(onClick = { trackForOptions = sound }) {
                                    Text("···", color = TextGray, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }

        // Mini Player Bar at bottom
        playerState.currentTrack?.let { currentTrack ->
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(SurfaceInput)
                    .clickable { showPlayerSheet = true }
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        AbstractCover(
                            style = currentTrack.id.hashCode(),
                            modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(currentTrack.title, color = TextWhite, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                            Text(currentTrack.author, color = TextGray, fontSize = 11.sp, maxLines = 1)
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { player.toggleLoop() }) {
                            Text("🔁", fontSize = 16.sp, color = if (playerState.isLooping) Color.White else TextMuted)
                        }
                        IconButton(onClick = { player.togglePlayPause() }) {
                            Text(if (playerState.isPlaying) "⏸" else "▶", color = Color.White, fontSize = 20.sp)
                        }
                    }
                }
            }
        }
    }

    // Modal Overlays
    if (showAddSoundScreen) {
        AddSoundScreen(
            recentSounds = sounds,
            onClose = { showAddSoundScreen = false },
            onSoundImported = { track, autoExport ->
                repository.addSound(track)
                showAddSoundScreen = false
                player.playTrack(track)
                Toast.makeText(context, "Added '${track.title}' to library!", Toast.LENGTH_SHORT).show()
            }
        )
    }

    if (showSettingsScreen) {
        SettingsScreen(
            repository = repository,
            onClose = { showSettingsScreen = false }
        )
    }

    selectedPlaylist?.let { pl ->
        PlaylistDetailScreen(
            playlist = pl,
            sounds = sounds,
            onBack = { selectedPlaylist = null },
            onPlayTrack = { trk, queue ->
                player.playTrack(trk, queue)
                showPlayerSheet = true
            },
            onPlayAll = { queue ->
                if (queue.isNotEmpty()) {
                    player.playTrack(queue.first(), queue)
                    showPlayerSheet = true
                }
            },
            onTrackOptions = { trk -> trackForOptions = trk }
        )
    }

    if (showPlayerSheet) {
        PlayerSheet(
            state = playerState,
            onPlayPause = { player.togglePlayPause() },
            onSeek = { player.seekTo(it) },
            onNext = { player.playNext() },
            onPrevious = { player.playPrevious() },
            onToggleLoop = { player.toggleLoop() },
            onToggleShuffle = { player.toggleShuffle() },
            onExportSpotify = { sound ->
                val ok = repository.exportTrackToSpotify(sound.id)
                Toast.makeText(context, if (ok) "Exported to Spotify Local Files!" else "Export failed", Toast.LENGTH_SHORT).show()
            },
            onOpenTrim = { sound ->
                showPlayerSheet = false
                trimTrackTarget = sound
            },
            onClose = { showPlayerSheet = false }
        )
    }

    trimTrackTarget?.let { track ->
        TrimDialog(
            track = track,
            onDismiss = { trimTrackTarget = null },
            onSaveTrim = { startMs, endMs ->
                repository.updateSound(track.copy(trimStartMs = startMs, trimEndMs = endMs))
                trimTrackTarget = null
                Toast.makeText(context, "Trim saved!", Toast.LENGTH_SHORT).show()
            }
        )
    }

    // Track options bottom dialog
    trackForOptions?.let { track ->
        AlertDialog(
            onDismissRequest = { trackForOptions = null },
            title = { Text(track.title, color = TextWhite, fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                repository.exportTrackToSpotify(track.id)
                                Toast.makeText(context, "Exported to Spotify!", Toast.LENGTH_SHORT).show()
                                trackForOptions = null
                            }
                            .padding(vertical = 12.dp)
                    ) {
                        Text("⬇ Export to Spotify Local Files", color = SpotifyGreen, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                trimTrackTarget = track
                                trackForOptions = null
                            }
                            .padding(vertical = 12.dp)
                    ) {
                        Text("✂ Trim & Loop", color = TextWhite, fontSize = 14.sp)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                repository.deleteSound(track.id)
                                trackForOptions = null
                            }
                            .padding(vertical = 12.dp)
                    ) {
                        Text("🗑 Delete from library", color = Color(0xFFEF4444), fontSize = 14.sp)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { trackForOptions = null }) {
                    Text("Close", color = TextGray)
                }
            },
            containerColor = SurfaceDark
        )
    }

    // New Playlist dialog
    if (showNewPlaylistDialog) {
        var plName by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showNewPlaylistDialog = false },
            title = { Text("New Playlist", color = TextWhite, fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = plName,
                    onValueChange = { plName = it },
                    placeholder = { Text("Playlist name", color = TextGray) },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color.White,
                        unfocusedBorderColor = SurfaceBorder,
                        focusedTextColor = TextWhite,
                        unfocusedTextColor = TextWhite,
                        focusedContainerColor = SurfaceInput,
                        unfocusedContainerColor = SurfaceInput
                    )
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (plName.isNotBlank()) {
                            repository.createPlaylist(plName.trim())
                            showNewPlaylistDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Text("Create", color = PureBlack, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showNewPlaylistDialog = false }) {
                    Text("Cancel", color = TextGray)
                }
            },
            containerColor = SurfaceDark
        )
    }
}
