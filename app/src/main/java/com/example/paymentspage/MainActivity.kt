package com.example.paymentspage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.paymentspage.navigation.Navigation
import com.example.paymentspage.ui.theme.PaymentsPageTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PaymentsPageTheme {
                Navigation()
            }
        }
    }
}