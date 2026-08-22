package com.kellelectricals.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

// The Kell Electricals app always runs in the Classical system's dark
// app-scope palette, regardless of the device's system theme — the design
// was deliberately locked to dark, not a light/dark pair.
private val KellColorScheme = darkColorScheme(
    background = KellBg,
    surface = KellSurface,
    onBackground = KellText,
    onSurface = KellText,
    primary = KellAccent,
    onPrimary = KellBg,
    secondary = KellAccent,
    outline = KellDivider,
)

@Composable
fun KellElectricalsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KellColorScheme,
        typography = KellMaterialTypography,
        content = content,
    )
}
