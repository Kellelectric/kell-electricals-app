package com.kellelectricals.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.kellelectricals.app.R

// Both families ship as single variable-weight fonts (regular + italic static
// axis), matching the two Google Fonts the Classical system pins:
// Cormorant Garamond (headings) and Lora (body).
val CormorantGaramond = FontFamily(
    Font(R.font.cormorant_garamond, weight = FontWeight.Normal, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.cormorant_garamond, weight = FontWeight.SemiBold, variationSettings = FontVariation.Settings(FontVariation.weight(600))),
    Font(R.font.cormorant_garamond_italic, weight = FontWeight.Normal, style = FontStyle.Italic, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.cormorant_garamond_italic, weight = FontWeight.SemiBold, style = FontStyle.Italic, variationSettings = FontVariation.Settings(FontVariation.weight(600))),
)

val Lora = FontFamily(
    Font(R.font.lora, weight = FontWeight.Normal, variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.lora, weight = FontWeight.SemiBold, variationSettings = FontVariation.Settings(FontVariation.weight(600))),
    Font(R.font.lora_italic, weight = FontWeight.Normal, style = FontStyle.Italic),
)

/**
 * Hand-picked text styles matching the h1–h6/p rules in styles.css and the
 * per-screen inline overrides in the .dc.html (most headings are rendered at
 * font-weight: 400 there, overriding the system's semibold default).
 */
object KellType {
    val h1Display = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontSize = 34.sp, lineHeight = 36.sp, letterSpacing = (-0.01).em)
    val h1 = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontSize = 32.sp, lineHeight = 36.sp)
    val h2 = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontSize = 24.sp, lineHeight = 28.sp)
    val h3 = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontSize = 19.sp, lineHeight = 23.sp)
    val h5 = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 20.sp)
    val h6 = TextStyle(fontFamily = Lora, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, letterSpacing = 0.08.em)
    val cardTitle = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 18.sp)
    val cardTitleLg = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontSize = 17.sp, lineHeight = 20.sp)
    val body = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 15.sp, lineHeight = 23.sp)
    val bodySmall = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 19.sp)
    val bodyTiny = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 17.sp)
    val eyebrow = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 11.sp, letterSpacing = 0.16.em)
    val cardKicker = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 10.sp, letterSpacing = 0.1.em)
    val note = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontStyle = FontStyle.Italic, fontSize = 12.5.sp)
    val tagline = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.Normal, fontStyle = FontStyle.Italic, fontSize = 19.sp)
    val button = TextStyle(fontFamily = CormorantGaramond, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
    val input = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 14.sp)
    val label = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 12.sp)
    val corner = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 10.sp, letterSpacing = 0.14.em)
    val tag = TextStyle(fontFamily = Lora, fontWeight = FontWeight.Normal, fontSize = 11.sp, letterSpacing = 0.02.em)
}

val KellMaterialTypography = Typography(
    bodyLarge = KellType.body,
    bodyMedium = KellType.bodySmall,
    bodySmall = KellType.bodyTiny,
    labelLarge = KellType.button,
    titleLarge = KellType.h1,
    titleMedium = KellType.h2,
    titleSmall = KellType.h3,
)
