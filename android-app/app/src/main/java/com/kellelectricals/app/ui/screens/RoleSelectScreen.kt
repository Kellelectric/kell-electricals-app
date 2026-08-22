package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellRoleCard
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

/** Shared role choice between clients and field technicians. */
@Composable
fun RoleSelectScreen(
    onClient: () -> Unit,
    onTechnician: () -> Unit,
    showTechnicianEntry: Boolean = true,
) {
    KellScreen(verticalPadding = 36.dp) {
        KellEyebrow("Kell Electricals")
        Text("Continue as", style = KellType.h2, color = KellText, modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Text(
            "Tell us which side of the job you're on.",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.65f),
            modifier = Modifier.padding(bottom = 30.dp),
        )

        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            KellRoleCard(
                initial = "C",
                title = "Client",
                subtitle = "Book a service and track your technician",
                onClick = onClient,
            )
            if (showTechnicianEntry) {
                KellRoleCard(
                    initial = "T",
                    title = "Field Technician",
                    subtitle = "View and manage your assigned jobs",
                    onClick = onTechnician,
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                "4.8★ from 187 Google reviews",
                style = KellType.bodyTiny,
                color = KellText.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 4.dp),
            )
            Text(
                "RC 1852579 · Abuja, Nigeria",
                style = KellType.tag,
                color = KellText.copy(alpha = 0.4f),
                textAlign = TextAlign.Center,
            )
        }
    }
}
