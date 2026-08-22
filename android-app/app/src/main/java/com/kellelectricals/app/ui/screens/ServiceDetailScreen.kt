package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

private val scope = listOf(
    "Load analysis and consumption audit",
    "System sizing (panels, battery bank, inverter capacity)",
    "Hybrid inverter and battery installation",
    "Grid/solar/generator integration",
    "Commissioning and performance testing",
)

@Composable
fun ServiceDetailScreen(onBook: () -> Unit) {
    KellScreen(scrollable = true, horizontalPadding = 24.dp, verticalPadding = 32.dp) {
        KellEyebrow("Energy & Solar")
        Text(
            "Solar & Inverter Systems",
            style = KellType.h2,
            color = KellText,
            modifier = Modifier.padding(top = 8.dp, bottom = 10.dp),
        )
        Text(
            "Load-analyzed solar and hybrid inverter systems sized for Nigeria's grid reality, not a generic panel count.",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.7f),
            modifier = Modifier.padding(bottom = 22.dp),
        )

        Text("Scope", style = KellType.h6, color = KellText, modifier = Modifier.padding(bottom = 10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.padding(bottom = 26.dp)) {
            scope.forEach { item ->
                Row {
                    Text("•  ", style = KellType.bodySmall, color = KellText.copy(alpha = 0.75f))
                    Text(item, style = KellType.bodySmall, color = KellText.copy(alpha = 0.75f))
                }
            }
        }

        KellButton(text = "Book this service", onClick = onBook, fillMaxWidth = true)
    }
}
