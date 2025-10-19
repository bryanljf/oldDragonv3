package com.olddragon.app.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = MedievalGold,
    secondary = MedievalBrown,
    background = DarkBackground
)

private val LightColorScheme = lightColorScheme(
    primary = MedievalBrown,
    secondary = MedievalGold,
    background = LightBackground
)

@Composable
fun OldDragonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        content = content
    )
}