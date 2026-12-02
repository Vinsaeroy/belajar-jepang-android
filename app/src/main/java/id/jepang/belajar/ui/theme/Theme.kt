package id.jepang.belajar.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * Tema Sakura (bunga sakura) — pink lembut, bukan polos.
 * Light: latar pink sangat muda, aksen pink sakura.
 * Dark: plum gelap bernuansa pink, bukan hitam polos.
 */
val SakuraPink = Color(0xFFE85A8A)
val SakuraDeep = Color(0xFFC7437A)
val SakuraLight = Color(0xFFF9C6D8)
val SakuraBlush = Color(0xFFFBDCE9)
val SakuraBackground = Color(0xFFFFF5F7)
val SakuraPlum = Color(0xFF3D2430)
val SakuraPlumDark = Color(0xFF2B1A24)

private val LightColors = lightColorScheme(
    primary = SakuraPink,
    onPrimary = Color.White,
    primaryContainer = SakuraBlush,
    onPrimaryContainer = Color(0xFF6B1D3A),
    secondary = Color(0xFFC76E9B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFBE3EE),
    tertiary = Color(0xFFF2A0BE),
    background = SakuraBackground,
    onBackground = SakuraPlum,
    surface = Color.White,
    onSurface = SakuraPlum,
    surfaceVariant = Color(0xFFFDEEF3),
    onSurfaceVariant = Color(0xFF6B4A5A)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFF78FB3),
    onPrimary = Color(0xFF4A1030),
    primaryContainer = Color(0xFF6E2A4A),
    onPrimaryContainer = Color(0xFFFFD9E8),
    secondary = Color(0xFFE8A0C0),
    onSecondary = Color(0xFF3D1226),
    secondaryContainer = Color(0xFF4A2C3E),
    tertiary = Color(0xFFF2A0BE),
    background = SakuraPlumDark,
    onBackground = Color(0xFFFFE9F1),
    surface = Color(0xFF3A2230),
    onSurface = Color(0xFFFFE9F1),
    surfaceVariant = Color(0xFF4A2C3E),
    onSurfaceVariant = Color(0xFFF2C9DA)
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
