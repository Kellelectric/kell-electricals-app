package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellButtonVariant
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellNote
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

@Composable
fun JobDetailScreen(onAccept: () -> Unit, onDecline: () -> Unit, onCallClient: () -> Unit) {
    KellScreen(scrollable = true, horizontalPadding = 24.dp, verticalPadding = 32.dp) {
        KellEyebrow("New assignment")
        Text(
            "Solar & Inverter Systems",
            style = KellType.h2,
            color = KellText,
            modifier = Modifier.padding(bottom = 6.dp),
        )
        Text(
            "Thu 27 · 11:00–13:00",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.65f),
            modifier = Modifier.padding(bottom = 10.dp),
        )
        KellNote("Logged by dispatch, 09:14", modifier = Modifier.padding(bottom = 22.dp))

        Column(verticalArrangement = Arrangement.spacedBy(14.dp), modifier = Modifier.padding(bottom = 26.dp)) {
            Column {
                KellEyebrow("Client", modifier = Modifier.padding(bottom = 4.dp))
                Row {
                    Text("Amaka Obi · ", style = KellType.bodySmall, color = KellText)
                    Text(
                        "+234 803 ··· ····",
                        style = KellType.bodySmall,
                        color = KellAccent,
                        modifier = Modifier.clickable(onClick = onCallClient),
                    )
                }
            }
            Column {
                KellEyebrow("Address", modifier = Modifier.padding(bottom = 4.dp))
                Text("741 Alexandria Crescent, Wuse 2, Abuja", style = KellType.bodySmall, color = KellText)
            }
            Column {
                KellEyebrow("Client notes", modifier = Modifier.padding(bottom = 4.dp))
                Text(
                    "Gate code is 4471. Park by the side entrance.",
                    style = KellType.bodySmall,
                    color = KellText.copy(alpha = 0.75f),
                )
            }
            Column {
                KellEyebrow("Scope from office", modifier = Modifier.padding(bottom = 4.dp))
                Text(
                    "Load analysis + hybrid inverter sizing consult. Bring clamp meter and thermal camera.",
                    style = KellType.bodySmall,
                    color = KellText.copy(alpha = 0.75f),
                )
            }
        }

        KellButton(text = "Accept job", onClick = onAccept, fillMaxWidth = true)
        KellButton(
            text = "Decline & return to queue",
            onClick = onDecline,
            variant = KellButtonVariant.Secondary,
            fillMaxWidth = true,
            modifier = Modifier.padding(top = 8.dp),
        )
    }
}
