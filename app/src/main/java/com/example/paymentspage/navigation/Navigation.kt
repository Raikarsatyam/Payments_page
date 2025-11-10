package com.example.paymentspage.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.paymentspage.presentation.paymentplan.PaymentDetailsScreen
import com.example.paymentspage.presentation.summary.PaymentSummaryScreen
import com.example.paymentspage.presentation.phoneselection.PhoneSelectionScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.PhoneSelection.route) {
        composable(Screen.PhoneSelection.route) {
            PhoneSelectionScreen(
                onNavigateToPaymentDetails = { name, price ->
                    navController.navigate(Screen.PaymentDetails.createRoute(name, price))
                }
            )
        }
        composable(Screen.PaymentDetails.route) {
            PaymentDetailsScreen(onNextClicked = { downPayment, months ->
                val name = it.arguments?.getString("name").orEmpty()
                val price = it.arguments?.getString("price")?.toDouble() ?: 0.0
                navController.navigate(Screen.PaymentSummary.createRoute(name, price, downPayment, months))
            })
        }
        composable(Screen.PaymentSummary.route) {
            PaymentSummaryScreen()
        }
    }
}
