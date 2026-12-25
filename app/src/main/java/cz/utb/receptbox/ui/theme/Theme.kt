package cz.utb.receptbox.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Rust,
    onPrimary = Color.White,
    primaryContainer = RustSoft,
    onPrimaryContainer = Rust,
    background = Cream,
    onBackground = Ink,
    surface = Cream,
    surfaceContainerLowest = Color.White,
    onSurface = Ink,
    surfaceContainer = BarCream,
    onSurfaceVariant = Muted,
    outlineVariant = Hairline,
    outline = ChipBorder
)

// Bez dynamic color, aby Android 12+ neprepísal farby z návrhu.
@Composable
fun ReceptBoxTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography, // z Type.kt
        content = content
    )
}