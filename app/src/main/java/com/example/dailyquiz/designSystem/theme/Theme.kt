package com.example.dailyquiz.designSystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = primary,
    primaryContainer = dark_white,
    onPrimaryContainer = grey,
    secondary = secondary,
    secondaryContainer = secondary_light,
    background = background,
    tertiary = border_stroke,
    tertiaryContainer = star_color
)

private val LightColorScheme = lightColorScheme(
    primary = primary,
    primaryContainer = dark_white,
    onPrimaryContainer = grey,
    secondary = secondary,
    secondaryContainer = secondary_light,
    background = background,
    tertiary = border_stroke,
    tertiaryContainer = star_color


    /* Other default colors to override
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

enum class ChosenTheme {
    AUTO,
    LIGHT,
    DARK,
}

@Composable
fun DailyQuizTheme(
    darkTheme: ChosenTheme = ChosenTheme.AUTO,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    /*val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme)
                dynamicDarkColorScheme(context)
            else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }*/

    val chosenColors = when (darkTheme) {
        ChosenTheme.DARK -> DarkColorScheme
        ChosenTheme.LIGHT -> LightColorScheme
        ChosenTheme.AUTO -> if (isSystemInDarkTheme()) DarkColorScheme else LightColorScheme
    }

    MaterialTheme(
        colorScheme = chosenColors,
        typography = Typography,
        content = content
    )
}