package com.example.dav.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = darkColorScheme(
    background = DeepInk,
    surface = FieldBg,
    primary = NeonLime,
    onPrimary = DeepInk,
    onBackground = SoftCream,
    onSurface = SoftCream,
)

@Composable
fun StudentFormTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = AppColorScheme, content = content)
}