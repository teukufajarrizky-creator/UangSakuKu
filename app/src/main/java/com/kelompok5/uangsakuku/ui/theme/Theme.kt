package com.kelompok5.uangsakuku.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SkemaTerang = lightColorScheme(
    primary = HijauPrimer,
    onPrimary = Color.White,
    primaryContainer = HijauKontainer,
    onPrimaryContainer = HijauDiAtasKontainer,
    secondary = AmberSekunder,
    onSecondary = Color.White,
    secondaryContainer = AmberKontainer,
    onSecondaryContainer = AmberDiAtasKontainer,
    tertiary = BiruTersier,
    onTertiary = Color.White,
    tertiaryContainer = BiruTersierKontainer,
    onTertiaryContainer = BiruDiAtasTersierKontainer,
    background = LatarTerang,
    onBackground = TeksTerang,
    surface = LatarTerang,
    onSurface = TeksTerang,
    surfaceVariant = VarianTerang,
    onSurfaceVariant = TeksVarianTerang,
    outline = GarisTerang,
    outlineVariant = GarisVarianTerang
)

private val SkemaGelap = darkColorScheme(
    primary = HijauPrimerGelap,
    onPrimary = Color(0xFF003826),
    primaryContainer = HijauKontainerGelap,
    onPrimaryContainer = HijauKontainer,
    secondary = AmberSekunderGelap,
    onSecondary = Color(0xFF492900),
    secondaryContainer = AmberKontainerGelap,
    onSecondaryContainer = AmberKontainer,
    tertiary = BiruTersierGelap,
    onTertiary = Color(0xFF0B3446),
    tertiaryContainer = BiruTersierKontainerGelap,
    onTertiaryContainer = BiruTersierKontainer,
    background = LatarGelap,
    onBackground = TeksGelap,
    surface = LatarGelap,
    onSurface = TeksGelap,
    surfaceVariant = VarianGelap,
    onSurfaceVariant = TeksVarianGelap,
    outline = GarisGelap,
    outlineVariant = VarianGelap
)

@Composable
fun UangSakuKuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) SkemaGelap else SkemaTerang,
        typography = Typography,
        content = content
    )
}
