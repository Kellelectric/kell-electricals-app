package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.R
import com.kellelectricals.app.ui.components.KellCorner
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellBg
import com.kellelectricals.app.ui.theme.KellDivider
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

/**
 * Splash — an asymmetric, page-numbered composition (not a centered logo
 * screen) with the brand mark, wordmark, tagline and certification line.
 * Tapping anywhere continues, standing in for the splash's timed dismissal.
 */
@Composable
fun SplashScreen(onContinue: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(KellBg)
            .clickable(onClick = onContinue)
            .padding(28.dp),
    ) {
        KellCorner("No. 001", modifier = Modifier.align(Alignment.TopStart))
        KellCorner("Abuja, NG", modifier = Modifier.align(Alignment.TopEnd))

        Column(
            modifier = Modifier.align(Alignment.CenterStart),
            horizontalAlignment = Alignment.Start,
        ) {
            Image(
                painter = painterResource(R.drawable.icon_mark),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .width(46.dp)
                    .height(46.dp)
                    .alpha(0.92f)
                    .padding(bottom = 22.dp),
            )
            Text(
                "Kell\nElectricals",
                style = KellType.h1Display,
                color = KellText,
                modifier = Modifier.width(260.dp),
            )
            Box(
                modifier = Modifier
                    .padding(top = 14.dp, bottom = 16.dp)
                    .width(64.dp)
                    .height(1.dp)
                    .background(KellAccent),
            )
            Text(
                "Engineering Trust. Powering Lives.",
                style = KellType.tagline,
                color = KellText,
                modifier = Modifier.padding(bottom = 10.dp),
            )
            Text(
                "COREN & NEMSA certified · 15+ years in the field",
                style = KellType.bodyTiny,
                color = KellText.copy(alpha = 0.55f),
            )
        }

        Column(modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(KellDivider),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.62f)
                        .height(1.dp)
                        .background(KellAccent),
                )
            }
        }
    }
}
