package com.example.paymentspage.presentation.summary

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.paymentspage.domain.model.PaymentDetails
import com.example.paymentspage.domain.use_case.CalculatePaymentUseCase
import com.example.paymentspage.utils.FormatUtils
import com.example.paymentspage.utils.StringResources
import dagger.hilt.android.lifecycle.HiltViewModel
import java.util.*
import javax.inject.Inject

/**
 * ViewModel for the payment summary screen.
 * Displays the final payment details and repayment schedule.
 */
@HiltViewModel
class PaymentSummaryViewModel @Inject constructor(
    private val calculatePaymentUseCase: CalculatePaymentUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val state: PaymentSummaryState

    init {
        val name = savedStateHandle.get<String>("name") ?: ""
        val price = savedStateHandle.get<String>("price")?.toDouble() ?: 0.0
        val downPayment = savedStateHandle.get<String>("downPayment")?.toInt() ?: 0
        val months = savedStateHandle.get<String>("months")?.toInt() ?: 0

        val paymentDetails = calculatePaymentUseCase(price, downPayment, months)
        val repaymentPlan = generateRepaymentPlan(months)

        state = PaymentSummaryState(
            phoneName = name,
            price = price,
            downPaymentPercentage = downPayment,
            months = months,
            paymentDetails = paymentDetails,
            repaymentPlan = repaymentPlan
        )
    }

    /**
     * Generates a repayment plan with due dates for each monthly payment.
     *
     * @param months The number of months for the payment term
     * @return List of payment number and due date pairs
     */
    private fun generateRepaymentPlan(months: Int): List<Pair<String, String>> {
        val plan = mutableListOf<Pair<String, String>>()
        val calendar = Calendar.getInstance()

        for (i in 1..months) {
            calendar.add(Calendar.MONTH, 1)
            val paymentLabel = String.format(StringResources.FORMAT_PAYMENT_NUMBER, i)
            val dueDate = FormatUtils.formatDate(calendar.time, StringResources.DATE_FORMAT_FULL)
            plan.add(paymentLabel to dueDate)
        }
        return plan
    }
}

/**
 * UI state for the payment summary screen.
 */
data class PaymentSummaryState(
    val phoneName: String = "",
    val price: Double = 0.0,
    val downPaymentPercentage: Int = 0,
    val months: Int = 0,
    val paymentDetails: PaymentDetails? = null,
    val repaymentPlan: List<Pair<String, String>> = emptyList()
)
