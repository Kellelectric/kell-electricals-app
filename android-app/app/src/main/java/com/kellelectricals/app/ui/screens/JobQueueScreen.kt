package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellButtonVariant
import com.kellelectricals.app.ui.components.KellCard
import com.kellelectricals.app.ui.components.KellCardKicker
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.components.KellTag
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

@Composable
fun JobQueueScreen(onAcceptFirstJob: () -> Unit, onJobDetail: () -> Unit) {
    KellScreen(scrollable = true, horizontalPadding = 24.dp, verticalPadding = 32.dp) {
        KellEyebrow("Chinedu Okafor · Staff ID KE-1042")
        Text("Today's jobs", style = KellType.h2, color = KellText, modifier = Modifier.padding(top = 8.dp, bottom = 22.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            KellCard(borderColor = KellAccent) {
                KellCardKicker("11:00 – 13:00 · New")
                Text("Solar & Inverter Systems", style = KellType.cardTitle, color = KellText)
                Text(
                    "Amaka Obi · 741 Alexandria Crescent, Wuse 2",
                    style = KellType.bodySmall,
                    color = KellText.copy(alpha = 0.8f),
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                ) {
                    KellButton(text = "Accept", onClick = onAcceptFirstJob, modifier = Modifier.weight(1f))
                    KellButton(
                        text = "Details",
                        onClick = onJobDetail,
                        variant = KellButtonVariant.Secondary,
                        modifier = Modifier.weight(1f),
                    )
                }
            }
            KellCard {
                KellCardKicker("14:30 – 15:30")
                Text("Fault Finding & Diagnostics", style = KellType.cardTitle, color = KellText)
                Text("Musa Bello · Gwarinpa", style = KellType.bodySmall, color = KellText.copy(alpha = 0.8f))
                KellTag("Accepted")
            }
            KellCard {
                KellCardKicker("Tomorrow, 09:00")
                Text("Preventive Maintenance", style = KellType.cardTitle, color = KellText)
                Text("Guzape Estate · Contract site", style = KellType.bodySmall, color = KellText.copy(alpha = 0.8f))
                KellTag("Accepted")
            }
        }
    }
}
