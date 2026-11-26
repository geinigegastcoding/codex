package com.melo.musicapp.ui.components

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URL

private val memoryCache = mutableMapOf<String, Bitmap>()

@Composable
fun AsyncImage(
    source: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    fallbackEmoji: String = "🎵"
) {
    var bitmap by remember(source) { mutableStateOf<Bitmap?>(memoryCache[source]) }

    LaunchedEffect(source) {
        if (source.isBlank()) return@LaunchedEffect
        if (memoryCache.containsKey(source)) {
            bitmap = memoryCache[source]
            return@LaunchedEffect
        }

        withContext(Dispatchers.IO) {
            val bmp = runCatching {
                if (source.startsWith("http://") || source.startsWith("https://")) {
                    val conn = URL(source).openConnection()
                    conn.connectTimeout = 8000
                    conn.readTimeout = 8000
                    conn.getInputStream().use { BitmapFactory.decodeStream(it) }
                } else {
                    val file = File(source)
                    if (file.exists()) BitmapFactory.decodeFile(file.absolutePath) else null
                }
            }.getOrNull()

            if (bmp != null) {
                memoryCache[source] = bmp
                withContext(Dispatchers.Main) {
                    bitmap = bmp
                }
            }
        }
    }

    if (bitmap != null) {
        Image(
            bitmap = bitmap!!.asImageBitmap(),
            contentDescription = contentDescription,
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = modifier.background(Color(0xFF222230)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = fallbackEmoji, fontSize = 24.sp)
        }
    }
}
