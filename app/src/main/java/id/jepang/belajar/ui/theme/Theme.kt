package id.jepang.belajar.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val RedJapan = Color(0xFFBC002D)
private val RedDark = Color(0xFF8F0022)
private val Cream = Color(0xFFFFF8F0)

private val LightColors = lightColorScheme(
    primary = RedJapan,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDAD6),
    secondary = Color(0xFF5D3A3A),
    background = Cream,
    surface = Color.White
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFFF8A80),
    onPrimary = Color.Black,
    primaryContainer = RedDark,
    secondary = Color(0xFFFFCDD2),
    background = Color(0xFF1C1B1F),
    surface = Color(0xFF2B2930)
)

@Composable
fun BelajarJepangTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        content = content
    )
}
