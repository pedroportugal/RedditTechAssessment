package com.pedroportugal.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.pedroportugal.demo.ui.theme.Typography

private val darkColorScheme = darkColorScheme(
    primary = primary,
    secondary = secondary,
    tertiary = accent
)

private val lightColorScheme = lightColorScheme(
    primary = primary,
    secondary = secondary,
    tertiary = accent,
    background = background
)

@Composable
fun DemoAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> darkColorScheme
        else -> lightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}