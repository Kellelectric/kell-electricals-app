package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellAvatarPlaceholder
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellButtonVariant
import com.kellelectricals.app.ui.components.KellCard
import com.kellelectricals.app.ui.components.KellCardKicker
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellIconBadge
import com.kellelectricals.app.ui.components.KellRowCard
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.components.KellTag
import com.kellelectricals.app.ui.components.KellTagVariant
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

private data class ServiceRow(val code: String, val name: String, val flagship: Boolean = false)

private val services = listOf(
    ServiceRow("SI", "Solar & Inverter Systems", flagship = true),
    ServiceRow("PW", "Panel Repair & Upgrades"),
    ServiceRow("CC", "CCTV & Surveillance"),
)

@Composable
fun HomeScreen(
    onServiceClick: (String) -> Unit,
    onSeeAllServices: () -> Unit,
    onCallEmergency: () -> Unit,
) {
    KellScreen(scrollable = true, horizontalPadding = 24.dp, verticalPadding = 32.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 26.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                KellEyebrow("Good afternoon", modifier = Modifier.padding(bottom = 2.dp))
                Text("Amaka", style = KellType.h3, color = KellText)
            }
            KellAvatarPlaceholder(size = 38.dp, borderColor = KellAccent)
        }

        KellCard(borderColor = KellAccent, modifier = Modifier.padding(bottom = 26.dp)) {
            KellCardKicker("24/7 emergency")
            Text(
                "Sparking, burning smell, total outage?",
                style = KellType.cardTitle,
                color = KellText,
            )
            KellButton(text = "Call +234 814 020 5895", onClick = onCallEmergency)
        }

        Text("Book a service", style = KellType.h5, color = KellText, modifier = Modifier.padding(bottom = 12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(bottom = 26.dp)) {
            services.forEach { service ->
                KellRowCard(modifier = Modifier.clickable { onServiceClick(service.name) }) {
                    KellIconBadge(service.code, size = 34.dp)
                    Text(service.name, style = KellType.bodySmall, color = KellText, modifier = Modifier.weight(1f))
                    if (service.flagship) {
                        KellTag("Flagship", variant = KellTagVariant.Accent)
                    }
                }
            }
            KellButton(text = "See all 17 services →", onClick = onSeeAllServices, variant = KellButtonVariant.Ghost)
        }

        Text("Your bookings", style = KellType.h5, color = KellText, modifier = Modifier.padding(bottom = 12.dp))
        KellRowCard {
            Text(
                "Panel inspection · Tomorrow, 10:00",
                style = KellType.bodySmall,
                color = KellText,
                modifier = Modifier.weight(1f),
            )
            KellTag("Confirmed")
        }
    }
}
