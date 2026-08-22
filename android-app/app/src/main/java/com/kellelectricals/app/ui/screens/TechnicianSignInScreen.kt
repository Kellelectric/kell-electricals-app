package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.components.KellTag
import com.kellelectricals.app.ui.components.KellTextField
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

@Composable
fun TechnicianSignInScreen(onSignIn: () -> Unit) {
    var staffId by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }

    KellScreen {
        KellEyebrow("Field Technician")
        Text("Staff sign in", style = KellType.h2, color = KellText, modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Text(
            "Use your staff ID and PIN issued by Kell Electricals.",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.65f),
            modifier = Modifier.padding(bottom = 30.dp),
        )

        KellTextField(
            label = "Staff ID",
            value = staffId,
            onValueChange = { staffId = it },
            placeholder = "e.g. KE-1042",
            modifier = Modifier.padding(bottom = 16.dp),
        )
        KellTextField(
            label = "PIN",
            value = pin,
            onValueChange = { pin = it },
            placeholder = "••••",
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.padding(bottom = 26.dp),
        )

        KellButton(text = "Sign in", onClick = onSignIn, fillMaxWidth = true)

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 26.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            KellTag("Internal use only")
        }
    }
}
