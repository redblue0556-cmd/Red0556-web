package com.red0556.temaku

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** bg = null berarti memakai wallpaper asli HP (jendela transparan). */
data class AppTheme(
    val id: String, val name: String, val bg: Brush?, val shape: Shape,
    val tile: Color, val text: Color, val accent: Color, val glass: Boolean = false
)

val Themes = listOf(
    AppTheme("bening", "Kaca Bening", null, RoundedCornerShape(26.dp),
        Color.Transparent, Color.White, Color(0xFFBDEBFF), glass = true),
    AppTheme("liquid", "Liquid Glass",
        Brush.linearGradient(listOf(Color(0xFF5B4BFF), Color(0xFF1FC8F0), Color(0xFFFF6FD0))),
        RoundedCornerShape(26.dp), Color.Transparent, Color.White, Color.White, glass = true),
    AppTheme("tengah", "Tengah Malam",
        Brush.verticalGradient(listOf(Color(0xFF0B1020), Color(0xFF1B2A4A))),
        CircleShape, Color(0xFF26345C), Color(0xFFE6ECFF), Color(0xFF7AA2FF)),
    AppTheme("sakura", "Sakura",
        Brush.verticalGradient(listOf(Color(0xFFFFE3EC), Color(0xFFFFB8D1))),
        RoundedCornerShape(18.dp), Color.White, Color(0xFF6B2740), Color(0xFFE0457B)),
    AppTheme("hutan", "Hutan",
        Brush.verticalGradient(listOf(Color(0xFF12361F), Color(0xFF2E6B3F))),
        RoundedCornerShape(50), Color(0xFF1E4A2C), Color(0xFFE8F5E0), Color(0xFF9BE37A)),
)

/** Ubin ikon: efek kaca (gradasi putih tipis + tepi berkilau) atau warna solid. */
fun Modifier.tile(t: AppTheme): Modifier = clip(t.shape).then(
    if (t.glass) Modifier
        .background(Brush.linearGradient(listOf(Color.White.copy(.30f), Color.White.copy(.07f))))
        .border(
            1.dp,
            Brush.linearGradient(listOf(Color.White.copy(.9f), Color.White.copy(.08f), Color.White.copy(.55f))),
            t.shape
        )
    else Modifier.background(t.tile)
)
