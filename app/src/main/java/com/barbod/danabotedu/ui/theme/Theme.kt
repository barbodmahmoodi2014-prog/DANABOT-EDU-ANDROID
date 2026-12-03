package com.barbod.danabotedu.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DanaColors = lightColorScheme(
    primary = Color(0xFF2457A6),
    onPrimary = Color.White,
    secondary = Color(0xFF16A085),
    background = Color(0xFFF5F7FB),
    surface = Color.White,
    onSurface = Color(0xFF202938)
)

@Composable
fun DanaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DanaColors,
        content = content
    )
}