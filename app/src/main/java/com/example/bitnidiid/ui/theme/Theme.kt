package com.example.bitnidiid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = NightAccent, onPrimary = NightOnAccent,
    tertiary = NightResult, onTertiary = NightOnResult,
    background = NightBackground, onBackground = NightText,
    surface = NightPanel, onSurface = NightText,
    surfaceVariant = NightMuted, onSurfaceVariant = NightSecondaryText,
    outline = NightOutline, outlineVariant = NightOutline,
    secondaryContainer = NightMuted, onSecondaryContainer = NightText
)
private val LightColors = lightColorScheme(
    primary = DayAccent, onPrimary = DayOnAccent,
    tertiary = DayResult, onTertiary = DayOnResult,
    background = DayBackground, onBackground = DayText,
    surface = DayPanel, onSurface = DayText,
    surfaceVariant = DayMuted, onSurfaceVariant = DaySecondaryText,
    outline = DayOutline, outlineVariant = DayOutline,
    secondaryContainer = DayMuted, onSecondaryContainer = DayText
)

@Composable
fun BitTheme(dark: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        typography = BitTypography,
        content = content
    )
}
