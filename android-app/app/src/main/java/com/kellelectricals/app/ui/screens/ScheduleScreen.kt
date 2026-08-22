package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellNote
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.components.KellSegOption
import com.kellelectricals.app.ui.components.KellTextField
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

private val dates = listOf("Wed 26", "Thu 27", "Fri 28")
private val timeSlotRows = listOf(
    listOf("9:00 – 11:00", "11:00 – 13:00"),
    listOf("14:00 – 16:00", "16:00 – 18:00"),
)

@Composable
fun ScheduleScreen(onConfirm: () -> Unit) {
    var address by remember { mutableStateOf("741 Alexandria Crescent, Wuse 2") }
    var notes by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf("Thu 27") }
    var selectedTime by remember { mutableStateOf("11:00 – 13:00") }

    KellScreen(scrollable = true, horizontalPadding = 24.dp, verticalPadding = 32.dp) {
        KellEyebrow("Solar & Inverter Systems")
        Text("Pick a time", style = KellType.h2, color = KellText, modifier = Modifier.padding(top = 8.dp, bottom = 22.dp))

        KellTextField(
            label = "Service address",
            value = address,
            onValueChange = { address = it },
            modifier = Modifier.padding(bottom = 18.dp),
        )

        Text("Date", style = KellType.h6, color = KellText, modifier = Modifier.padding(bottom = 10.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
        ) {
            dates.forEach { date ->
                KellSegOption(
                    text = date,
                    selected = date == selectedDate,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        Text("Time", style = KellType.h6, color = KellText, modifier = Modifier.padding(bottom = 10.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(bottom = 26.dp)) {
            timeSlotRows.forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    row.forEach { slot ->
                        KellSegOption(
                            text = slot,
                            selected = slot == selectedTime,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }

        KellTextField(
            label = "Notes for the technician (optional)",
            value = notes,
            onValueChange = { notes = it },
            placeholder = "Gate code, parking, access notes…",
            singleLine = false,
            minLines = 2,
            modifier = Modifier.padding(bottom = 10.dp),
        )
        KellNote(
            "— goes straight to dispatch, not just the technician",
            modifier = Modifier.padding(bottom = 24.dp),
        )

        KellButton(text = "Confirm booking", onClick = onConfirm, fillMaxWidth = true)
    }
}
