package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellOtpBox
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

@Composable
fun VerifyOtpScreen(onVerified: () -> Unit, onResend: () -> Unit) {
    KellScreen(horizontalAlignment = Alignment.CenterHorizontally) {
        KellEyebrow("Verify", modifier = Modifier.fillMaxWidth())
        Text(
            "Enter the code",
            style = KellType.h2,
            color = KellText,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 40.dp, bottom = 8.dp),
        )
        Text(
            "Sent to +234 814 020 5895",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.65f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
        )

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(bottom = 28.dp)) {
            KellOtpBox("4", active = false)
            KellOtpBox("8", active = false)
            KellOtpBox("2", active = false)
            KellOtpBox("", active = true)
            KellOtpBox("", active = false)
            KellOtpBox("", active = false)
        }

        KellButton(text = "Verify and continue", onClick = onVerified, fillMaxWidth = true)

        Row(modifier = Modifier.padding(top = 20.dp)) {
            Text("Didn't get it? ", style = KellType.bodyTiny, color = KellText.copy(alpha = 0.8f))
            Text(
                "Resend in 0:28",
                style = KellType.bodyTiny,
                color = KellAccent,
                modifier = Modifier.clickable(onClick = onResend),
            )
        }
    }
}
