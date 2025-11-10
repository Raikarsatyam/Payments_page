package com.example.paymentspage.domain.model

/**
 * Represents the calculated payment details for a phone purchase.
 *
 * @property downPaymentAmount The amount to be paid upfront
 * @property outstandingAmount The total amount to be paid over the payment term (including interest)
 * @property monthlyPayment The amount to be paid each month
 */
data class PaymentDetails(
    val downPaymentAmount: Double,
    val outstandingAmount: Double,
    val monthlyPayment: Double
)

