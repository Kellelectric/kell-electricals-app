package com.kellelectricals.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.kellelectricals.app.ui.components.KellButton
import com.kellelectricals.app.ui.components.KellDividerLine
import com.kellelectricals.app.ui.components.KellEyebrow
import com.kellelectricals.app.ui.components.KellScreen
import com.kellelectricals.app.ui.components.KellTextField
import com.kellelectricals.app.ui.theme.KellAccent
import com.kellelectricals.app.ui.theme.KellText
import com.kellelectricals.app.ui.theme.KellType

/**
 * Client sign-in. `isPasswordLogin` mirrors the design's `loginMethod`
 * prop (default OTP): OTP mode shows a hint line instead of a password
 * field and the CTA reads "Send code"; password mode shows the field and
 * "Sign in".
 */
@Composable
fun ClientSignInScreen(
    onSignIn: () -> Unit,
    onCreateAccount: () -> Unit,
    onCallSupport: () -> Unit,
    isPasswordLogin: Boolean = false,
) {
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    KellScreen {
        KellEyebrow("Client")
        Text("Sign in", style = KellType.h2, color = KellText, modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Text(
            "Use the phone number on your account.",
            style = KellType.bodySmall,
            color = KellText.copy(alpha = 0.65f),
            modifier = Modifier.padding(bottom = 30.dp),
        )

        KellTextField(
            label = "Phone number",
            value = phone,
            onValueChange = { phone = it },
            placeholder = "+234 8XX XXX XXXX",
            keyboardType = KeyboardType.Phone,
            modifier = Modifier.padding(bottom = 16.dp),
        )

        if (isPasswordLogin) {
            KellTextField(
                label = "Password",
                value = password,
                onValueChange = { password = it },
                placeholder = "••••••••",
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.padding(bottom = 20.dp),
            )
        } else {
            Text(
                "We'll text a one-time code to this number.",
                style = KellType.bodyTiny,
                color = KellText.copy(alpha = 0.6f),
                modifier = Modifier.padding(bottom = 20.dp),
            )
        }

        KellButton(
            text = if (isPasswordLogin) "Sign in" else "Send code",
            onClick = onSignIn,
            fillMaxWidth = true,
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp)
                .wrapContentWidth(Alignment.CenterHorizontally),
        ) {
            Text("New to Kell Electricals? ", style = KellType.bodySmall, color = KellText.copy(alpha = 0.85f))
            Text(
                "Create an account",
                style = KellType.bodySmall,
                color = KellAccent,
                modifier = Modifier.clickable(onClick = onCreateAccount),
            )
        }

        KellDividerLine(modifier = Modifier.padding(vertical = 18.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentWidth(Alignment.CenterHorizontally),
        ) {
            Text("Need help? Call ", style = KellType.bodyTiny, color = KellText.copy(alpha = 0.5f))
            Text(
                "+234 814 020 5895",
                style = KellType.bodyTiny,
                color = KellAccent,
                modifier = Modifier.clickable(onClick = onCallSupport),
            )
        }
    }
}
