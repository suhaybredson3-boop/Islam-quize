package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.DarkThemeMode

private val MuhanadLightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = Color.White,
    primaryContainer = EmeraldSoftContainer,
    onPrimaryContainer = EmeraldOnSoftContainer,
    secondary = GoldAccent,
    onSecondary = Color.White,
    secondaryContainer = GoldSoftContainer,
    onSecondaryContainer = GoldOnSoftContainer,
    tertiary = EmeraldDark,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightCardSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = LightOutline,
    outlineVariant = LightOutline,
    error = IncorrectRed,
    onError = Color.White,
    errorContainer = IncorrectContainerLight,
    onErrorContainer = IncorrectRed
)

private val MuhanadDarkColorScheme = darkColorScheme(
    primary = Color(0xFF42C273),
    onPrimary = EmeraldDeep,
    primaryContainer = EmeraldDark,
    onPrimaryContainer = EmeraldSoftContainer,
    secondary = GoldLight,
    onSecondary = GoldOnSoftContainer,
    secondaryContainer = Color(0xFF46360D),
    onSecondaryContainer = GoldSoftContainer,
    tertiary = EmeraldPrimary,
    onTertiary = Color.White,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkOutline,
    outlineVariant = DarkOutline,
    error = IncorrectRedDark,
    onError = IncorrectContainerDark,
    errorContainer = IncorrectContainerDark,
    onErrorContainer = IncorrectRedDark
)

val MuhanadShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MuhanadTheme(
    darkThemeMode: DarkThemeMode = DarkThemeMode.SYSTEM,
    isArabic: Boolean = false,
    content: @Composable () -> Unit
) {
    val useDark = when (darkThemeMode) {
        DarkThemeMode.SYSTEM -> isSystemInDarkTheme()
        DarkThemeMode.LIGHT -> false
        DarkThemeMode.DARK -> true
    }
    val colorScheme = if (useDark) MuhanadDarkColorScheme else MuhanadLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = muhanadTypography(isArabic = isArabic),
        shapes = MuhanadShapes,
        content = content
    )
}
