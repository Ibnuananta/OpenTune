package com.ibnu.opentune.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkScheme: ColorScheme = darkColorScheme(
    background = Night,
    surface = Color.White.copy(alpha = 0.08f),
    primary = PrismCyan,
    secondary = PrismPurple,
    tertiary = PrismPink,
    onBackground = Color.White,
    onSurface = Color.White,
    onPrimary = Night
)

@Composable
fun OpenTuneTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkScheme,
        typography = Typography,
        content = content
    )
}
