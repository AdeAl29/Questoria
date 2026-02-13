package com.lifesidequest.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.lifesidequest.domain.model.ThemeMode

private val LightColors: ColorScheme = lightColorScheme(
    primary = EmeraldGreen,
    onPrimary = CloudWhite,
    primaryContainer = ForestGreen,
    onPrimaryContainer = CloudWhite,
    secondary = SunriseGold,
    onSecondary = SlateDark,
    background = CloudWhite,
    onBackground = SlateDark,
    surface = ColorTokens.lightSurface,
    onSurface = SlateDark,
    error = DangerRed,
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = MistBlue,
    onPrimary = SlateDark,
    primaryContainer = DeepTeal,
    onPrimaryContainer = CloudWhite,
    secondary = EmberOrange,
    onSecondary = CloudWhite,
    background = ColorTokens.darkBackground,
    onBackground = CloudWhite,
    surface = ColorTokens.darkSurface,
    onSurface = CloudWhite,
    error = DangerRed,
)

@Composable
fun LifeSideQuestTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = LifeSideQuestTypography,
        content = content,
    )
}

object ColorTokens {
    val lightSurface = androidx.compose.ui.graphics.Color(0xFFF8F3E9)
    val darkBackground = androidx.compose.ui.graphics.Color(0xFF0F1418)
    val darkSurface = androidx.compose.ui.graphics.Color(0xFF162028)
}

