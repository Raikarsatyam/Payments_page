package com.example.paymentspage.domain.use_case

import com.example.paymentspage.domain.model.PaymentDetails
import kotlin.math.pow

/**
 * Use case for calculating payment details based on price, down payment, and payment term.
 *
 * Uses a fixed annual interest rate of 15% to calculate monthly payments.
 */
class CalculatePaymentUseCase {
    companion object {
        private const val ANNUAL_INTEREST_RATE = 0.15
    }

    /**
     * Calculates payment details for a phone purchase.
     *
     * @param price The total price of the phone
     * @param downPaymentPercentage The percentage of the price to be paid upfront (15, 20, 30, or 50)
     * @param months The number of months for the payment term (4, 6, or 9)
     * @return PaymentDetails containing down payment, outstanding amount, and monthly payment
     */
    operator fun invoke(price: Double, downPaymentPercentage: Int, months: Int): PaymentDetails {
        require(price > 0) { "Price must be greater than 0" }
        require(downPaymentPercentage in 1..100) { "Down payment percentage must be between 1 and 100" }
        require(months > 0) { "Months must be greater than 0" }

        val downPaymentAmount = price * (downPaymentPercentage / 100.0)
        val loanAmount = price - downPaymentAmount
        val monthlyInterestRate = ANNUAL_INTEREST_RATE / 12
        
        val monthlyPayment = loanAmount * 
            (monthlyInterestRate * (1 + monthlyInterestRate).pow(months)) / 
            ((1 + monthlyInterestRate).pow(months) - 1)
        
        val outstandingAmount = monthlyPayment * months

        return PaymentDetails(
            downPaymentAmount = downPaymentAmount,
            outstandingAmount = outstandingAmount,
            monthlyPayment = monthlyPayment
        )
    }
}
