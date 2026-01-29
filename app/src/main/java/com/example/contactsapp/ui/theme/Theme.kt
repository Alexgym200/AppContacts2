package com.example.contactsapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = TealPrimary,
    secondary = DarkBlueSecondary,
    tertiary = LightAqua,
    background = NavyBackground
)

private val LightColorScheme = lightColorScheme(
    primary = TealPrimary,
    secondary = DarkBlueSecondary,
    tertiary = LightAqua
)

@Composable
fun ContactsappTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}