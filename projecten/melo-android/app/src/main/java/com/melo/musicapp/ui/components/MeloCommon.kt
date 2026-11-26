package com.melo.musicapp.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.melo.musicapp.ui.theme.*

@Composable
fun MeloLogo(modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.size(20.dp, 14.dp)) {
            val path = Path().apply {
                moveTo(2f, size.height * 0.7f)
                cubicTo(
                    size.width * 0.25f, 0f,
                    size.width * 0.35f, size.height * 1.2f,
                    size.width * 0.6f, size.height * 0.4f
                )
                cubicTo(
                    size.width * 0.75f, 0f,
                    size.width * 0.85f, size.height * 0.8f,
                    size.width - 2f, size.height * 0.3f
                )
            }
            drawPath(
                path = path,
                color = Color.White,
                style = Stroke(width = 3.5f)
            )
        }
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "melo",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            letterSpacing = (-0.5).sp
        )
    }
}

@Composable
fun AbstractCover(
    style: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(Color(0xFF111113))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            when (style % 6) {
                0 -> {
                    // Metallic wave lines
                    val brush = Brush.linearGradient(
                        listOf(Color(0xFF888899), Color(0xFF222228), Color(0xFFCCCCCC), Color(0xFF111114))
                    )
                    drawRect(brush)
                    for (i in 0..8) {
                        val y = size.height * (i / 8f)
                        drawLine(
                            color = Color(0x33FFFFFF),
                            start = Offset(0f, y),
                            end = Offset(size.width, y + size.height * 0.2f),
                            strokeWidth = 2f
                        )
                    }
                }
                1 -> {
                    // Eclipse / Solar ring orb (as seen in "after hours" Now Playing!)
                    drawRect(Color.Black)
                    val center = Offset(size.width / 2, size.height / 2)
                    val radius = size.width * 0.38f
                    val glowBrush = Brush.radialGradient(
                        colors = listOf(Color.Transparent, Color(0x44E0E0E0), Color(0xAAFFFFFF), Color.Transparent),
                        center = center,
                        radius = radius * 1.35f
                    )
                    drawCircle(brush = glowBrush, radius = radius * 1.25f, center = center)
                    drawCircle(color = Color.White, radius = radius, center = center, style = Stroke(width = 4f))
                    drawCircle(color = Color.Black, radius = radius - 2f, center = center)
                }
                2 -> {
                    // Perspective Wireframe tunnel / Road (as in "Night drive" screenshot!)
                    drawRect(Color.Black)
                    val vp = Offset(size.width * 0.5f, size.height * 0.35f)
                    // Horizon
                    drawLine(Color(0x88FFFFFF), Offset(0f, vp.y), Offset(size.width, vp.y), 2f)
                    // Vanishing lines
                    for (i in -4..4) {
                        drawLine(
                            Color(0x99FFFFFF),
                            vp,
                            Offset(size.width * 0.5f + i * (size.width * 0.25f), size.height),
                            2f
                        )
                    }
                    // Horizontal grids
                    for (i in 1..6) {
                        val frac = (i * i) / 36f
                        val y = vp.y + (size.height - vp.y) * frac
                        drawLine(Color(0x66FFFFFF), Offset(0f, y), Offset(size.width, y), 1.5f)
                    }
                }
                3 -> {
                    // Radial starburst / Sun rays (as in "golden hour")
                    drawRect(Color.Black)
                    val center = Offset(size.width / 2, size.height)
                    for (deg in 0..180 step 6) {
                        val rad = Math.toRadians(deg.toDouble())
                        val end = Offset(
                            (center.x + Math.cos(rad) * size.width * 1.2f).toFloat(),
                            (center.y - Math.sin(rad) * size.height * 1.2f).toFloat()
                        )
                        drawLine(Color(0x77FFFFFF), center, end, 2f)
                    }
                }
                4 -> {
                    // Halftone / Dots / Noise gradient
                    val brush = Brush.verticalGradient(listOf(Color(0xFF555566), Color(0xFF101014)))
                    drawRect(brush)
                    for (x in 4 until size.width.toInt() step 12) {
                        for (y in 4 until size.height.toInt() step 12) {
                            val alpha = ((x + y) % 50) / 100f
                            drawCircle(Color.White.copy(alpha = alpha), radius = 2f, center = Offset(x.toFloat(), y.toFloat()))
                        }
                    }
                }
                else -> {
                    // Concentric rings
                    drawRect(Color(0xFF141418))
                    val center = Offset(size.width / 2, size.height / 2)
                    for (r in 10..size.width.toInt() / 2 step 14) {
                        drawCircle(Color(0x44FFFFFF), radius = r.toFloat(), center = center, style = Stroke(width = 1.5f))
                    }
                }
            }
        }
    }
}
