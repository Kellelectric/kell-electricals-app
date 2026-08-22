package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kellelectricals.app.ui.components.KellAvatarPlaceholder
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellButtonVariant
import com.kellelectricals.app.ui.components.KellCard
import com.kellelectricals.app.ui.components.KellCardKicker
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

@Composable
fun BookingConfirmedScreen(onViewBooking: () -> Unit, onBackHome: () -> Unit) {
    KellScreen(horizontalPadding = 24.dp, verticalPadding = 32.dp, horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .padding(top = 40.dp, bottom = 22.dp)
                .size(56.dp)
                .border(1.dp, KellAccent, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text("✓", style = KellType.h1.copy(fontSize = 26.sp), color = KellAccent)
        }
        Text("Booking confirmed", style = KellType.h2, color = KellText, modifier = Modifier.padding(bottom = 8.dp))
        Text(
            "Solar & Inverter Systems · Thu 27, 11:00–13:00",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.65f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 28.dp),
        )

        KellCard(modifier = Modifier.padding(bottom = 26.dp)) {
            KellCardKicker("Your technician")
            Row(verticalAlignment = Alignment.CenterVertically) {
                KellAvatarPlaceholder(size = 44.dp)
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Chinedu Okafor", style = KellType.cardTitle, color = KellText)
                    Text(
                        "Solar & Power Systems · 6 yrs",
                        style = KellType.bodyTiny,
                        color = KellText.copy(alpha = 0.6f),
                    )
                }
            }
        }

        KellButton(text = "View booking", onClick = onViewBooking, fillMaxWidth = true)
        KellButton(
            text = "Back to home",
            onClick = onBackHome,
            variant = KellButtonVariant.Ghost,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}
