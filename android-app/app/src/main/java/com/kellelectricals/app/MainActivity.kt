package com.kellelectricals.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.kellelectricals.app.navigation.KellNavGraph
import com.kellelectricals.app.ui.theme.KellElectricalsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KellElectricalsTheme {
                KellNavGraph()
            }
        }
    }
}
