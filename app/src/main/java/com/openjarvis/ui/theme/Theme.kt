package com.openjarvis.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

object VoidColor {
    val Void950 = Color(0xFF05050A)
    val Void900 = Color(0xFF0B0B14)
    val Void800 = Color(0xFF131322)
    val Void700 = Color(0xFF1D1D33)
    val Void600 = Color(0xFF2B2B47)

    val Violet = Color(0xFF8B5CF6)
    val VioletDim = Color(0xFF6D28D9)
    val Cyan = Color(0xFF06B6D4)
    val Green = Color(0xFF10B981)
    val Amber = Color(0xFFF59E0B)
    val Red = Color(0xFFEF4444)

    val TextPrimary = Color(0xFFF8FAFC)
    val TextSecondary = Color(0xFF94A3B8)
    val TextDisabled = Color(0xFF475569)

    val BorderSubtle = Color(0xFF1E293B)
    val BorderGlow = Color(0xFF7C3AED)
}

private val VoidDarkColorScheme = darkColorScheme(
    primary = VoidColor.Violet,
    secondary = VoidColor.Cyan,
    background = VoidColor.Void950,
    surface = VoidColor.Void900,
    error = VoidColor.Red,
    onPrimary = VoidColor.TextPrimary,
    onSecondary = VoidColor.TextPrimary,
    onBackground = VoidColor.TextPrimary,
    onSurface = VoidColor.TextPrimary,
    onError = VoidColor.TextPrimary
)

@Composable
fun OpenJarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = VoidDarkColorScheme,
        content = content
    )
}
