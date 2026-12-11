package com.example.conversorapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF006659),
    onPrimary = Color.White,
    secondaryContainer = Color(0xFFD8EEE8),
    onSecondaryContainer = Color(0xFF153D35),
    background = Color(0xFFEEF4F2),
    onBackground = Color(0xFF142923),
    surface = Color(0xFFEEF4F2),
    onSurface = Color(0xFF142923),
    surfaceContainerLow = Color.White,
    onSurfaceVariant = Color(0xFF465F57),
    outline = Color(0xFF6D857C)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF8BDDCB),
    onPrimary = Color(0xFF00382F),
    secondaryContainer = Color(0xFF23443D),
    onSecondaryContainer = Color(0xFFCAEBE1),
    background = Color(0xFF101D1B),
    onBackground = Color(0xFFE6F1ED),
    surface = Color(0xFF101D1B),
    onSurface = Color(0xFFE6F1ED),
    surfaceContainerLow = Color(0xFF192A27),
    onSurfaceVariant = Color(0xFFBACFC7),
    outline = Color(0xFF8BA199)
)

@Composable
fun ConversorAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
