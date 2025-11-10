package com.example.paymentspage.navigation

sealed class Screen(val route: String) {
    object PhoneSelection : Screen("phone_selection")
    object PaymentDetails : Screen("payment_details/{name}/{price}") {
        fun createRoute(name: String, price: Double) = "payment_details/$name/$price"
    }
    object PaymentSummary : Screen("payment_summary/{name}/{price}/{downPayment}/{months}") {
        fun createRoute(name: String, price: Double, downPayment: Int, months: Int) =
            "payment_summary/$name/$price/$downPayment/$months"
    }
}
