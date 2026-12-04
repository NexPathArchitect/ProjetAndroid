package com.lismoica.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = BleuFonce,
    onPrimary = Blanc,
    primaryContainer = BleuPale,
    onPrimaryContainer = Noir,
    secondary = BleuFonce,
    onSecondary = Blanc,
    background = Blanc,
    onBackground = Noir,
    surface = Blanc,
    onSurface = Noir,
    surfaceVariant = GrisClair,
    onSurfaceVariant = Noir,
    error = RougeErreur,
    onError = Blanc
)

private val DarkColorScheme = darkColorScheme(
    primary = Jaune,
    onPrimary = NoirFond,
    primaryContainer = JauneFonce,
    onPrimaryContainer = Blanc,
    secondary = Jaune,
    onSecondary = NoirFond,
    background = NoirFond,
    onBackground = Blanc,
    surface = NoirFond,
    onSurface = Blanc,
    surfaceVariant = GrisFonce,
    onSurfaceVariant = Blanc,
    error = RougeErreurSombre,
    onError = NoirFond
)

/**
 * Thème accessible de Lis-moi ça.
 * Pas de couleurs dynamiques (Android 12+) : elles suivent le fond d'écran
 * et ne garantissent pas le contraste dont les aînés ont besoin.
 */
@Composable
fun LisMoiCaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}