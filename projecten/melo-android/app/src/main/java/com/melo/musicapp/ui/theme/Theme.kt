package com.melo.musicapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PureBlack = Color(0xFF000000)
val SurfaceDark = Color(0xFF121214)
val SurfaceInput = Color(0xFF1C1C1E)
val SurfaceVariantDark = Color(0xFF1C1C1E)
val SurfaceCard = Color(0xFF161618)
val SurfaceBorder = Color(0xFF242428)
val TextWhite = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFFFFFFFF)
val TextGray = Color(0xFF8E8E93)
val TextSecondary = Color(0xFF8E8E93)
val TextMuted = Color(0xFF636366)
val SpotifyGreen = Color(0xFF1DB954)
val AccentViolet = Color(0xFFFFFFFF)
val AccentVioletLight = Color(0xFF8E8E93)
val AccentWhite = Color(0xFFFFFFFF)
val DangerRed = Color(0xFFEF4444)

private val MeloColorScheme = darkColorScheme(
    primary = AccentWhite,
    onPrimary = PureBlack,
    secondary = SpotifyGreen,
    onSecondary = PureBlack,
    background = PureBlack,
    surface = SurfaceDark,
    surfaceVariant = SurfaceInput,
    onBackground = TextWhite,
    onSurface = TextWhite
)

@Composable
fun MeloTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MeloColorScheme,
        content = content
    )
}
