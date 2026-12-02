package com.kyros.airmouse.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KyrosDarkColors = darkColorScheme(
    primary = Color(0xFF00E5FF),
    secondary = Color(0xFF7C4DFF),
    background = Color(0xFF0D1117),
    surface = Color(0xFF161B22)
)

@Composable
fun KyrosTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KyrosDarkColors,
        content = content
    )
}
