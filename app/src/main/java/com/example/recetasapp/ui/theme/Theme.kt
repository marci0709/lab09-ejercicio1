package com.example.recetasapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EsquemaRecetas = lightColorScheme(
    primary = Color(0xFFE65100),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFE0B2),
    onPrimaryContainer = Color(0xFF3E1A00),
    secondary = Color(0xFF6D4C41),
    background = Color(0xFFFFF8F1),
    onBackground = Color(0xFF2B1B12),
    surface = Color.White,
    onSurface = Color(0xFF2B1B12),
    onSurfaceVariant = Color(0xFF6B5A50)
)

@Composable
fun RecetasAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaRecetas,
        typography = Typography,
        content = content
    )
}