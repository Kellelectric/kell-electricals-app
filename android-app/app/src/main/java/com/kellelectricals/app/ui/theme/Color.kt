package com.kellelectricals.app.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Classical design system, dark app-scope override (see the .kell-app block
 * in the source `.dc.html`): near-black ground, warm off-white text, a gold
 * accent pulled from the system's --color-accent-400 step.
 *
 * Muted text throughout the source CSS is expressed as
 * `color-mix(in srgb, var(--color-text) N%, transparent)` — that's just
 * KellText at N% alpha, so call sites use `KellText.copy(alpha = 0.N)`
 * rather than a named color per opacity step.
 */
val KellBgOuter = Color(0xFF0E0D0C) // page ground behind the app surface
val KellBg = Color(0xFF14120F)
val KellSurface = Color(0xFF1C1916)
val KellText = Color(0xFFF5F2EC)
val KellDivider = Color(0x29F5F2EC) // color-mix(in srgb, text 16%, transparent)

val KellAccent = Color(0xFFE1AD66) // --color-accent-400 (used as --color-accent in dark mode)
val KellAccent300 = Color(0xFFFACB8D)
val KellAccentTagBg = Color(0xFFFFF3E4) // --color-accent-100
val KellAccentTagFg = Color(0xFF5A3B0A) // --color-accent-800
