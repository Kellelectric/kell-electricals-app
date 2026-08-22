package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.components.KellTextField
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

@Composable
fun CreateAccountScreen(onCreate: () -> Unit) {
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    KellScreen(scrollable = true) {
        KellEyebrow("Client")
        Text("Create your account", style = KellType.h2, color = KellText, modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Text(
            "A few details so we can match the right technician to your job.",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.65f),
            modifier = Modifier.padding(bottom = 26.dp),
        )

        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            KellTextField(
                label = "Full name",
                value = fullName,
                onValueChange = { fullName = it },
                placeholder = "e.g. Amaka Obi",
            )
            KellTextField(
                label = "Phone number",
                value = phone,
                onValueChange = { phone = it },
                placeholder = "+234 8XX XXX XXXX",
                keyboardType = KeyboardType.Phone,
            )
            KellTextField(
                label = "Email (optional)",
                value = email,
                onValueChange = { email = it },
                placeholder = "you@email.com",
                keyboardType = KeyboardType.Email,
            )
            KellTextField(
                label = "Service address",
                value = address,
                onValueChange = { address = it },
                placeholder = "Street, district, Abuja",
            )
        }

        Text(
            "By continuing you agree to Kell Electricals' service terms and privacy notice.",
            style = KellType.bodyTiny,
            color = KellText.copy(alpha = 0.5f),
            modifier = Modifier.padding(top = 20.dp, bottom = 9.dp),
        )
        KellButton(text = "Create account", onClick = onCreate, fillMaxWidth = true)
    }
}
