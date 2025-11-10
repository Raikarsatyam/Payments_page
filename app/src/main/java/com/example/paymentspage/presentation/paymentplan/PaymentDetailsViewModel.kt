package com.example.paymentspage.presentation.paymentplan

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.paymentspage.domain.model.PaymentDetails
import com.example.paymentspage.domain.use_case.CalculatePaymentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PaymentDetailsViewModel @Inject constructor(
    private val calculatePaymentUseCase: CalculatePaymentUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = mutableStateOf(PaymentDetailsState())
    val state: State<PaymentDetailsState> = _state

    private val phoneName: String = savedStateHandle.get<String>("name") ?: ""
    private val phonePrice: Double = savedStateHandle.get<String>("price")?.toDouble() ?: 0.0

    init {
        _state.value = _state.value.copy(
            phoneName = phoneName,
            price = phonePrice,
            updatedPrice = phonePrice
        )
    }

    fun onEvent(event: PaymentDetailsEvent) {
        when (event) {
            is PaymentDetailsEvent.DownPaymentChanged -> {
                _state.value = _state.value.copy(
                    downPaymentPercentage = event.percentage,
                    updatedPrice = phonePrice - (phonePrice * event.percentage / 100.0)
                )
                calculatePayment()
            }
            is PaymentDetailsEvent.MonthsChanged -> {
                _state.value = _state.value.copy(
                    months = event.months
                )
                calculatePayment()
            }
        }
    }

    private fun calculatePayment() {
        val currentState = _state.value
        if (currentState.downPaymentPercentage != null && currentState.months != null) {
            val paymentDetails = calculatePaymentUseCase(
                price = phonePrice,
                downPaymentPercentage = currentState.downPaymentPercentage,
                months = currentState.months
            )
            _state.value = currentState.copy(
                paymentDetails = paymentDetails
            )
        }
    }
}

data class PaymentDetailsState(
    val phoneName: String = "",
    val price: Double = 0.0,
    val updatedPrice: Double = 0.0,
    val downPaymentPercentage: Int? = null,
    val months: Int? = null,
    val paymentDetails: PaymentDetails? = null
)

sealed class PaymentDetailsEvent {
    data class DownPaymentChanged(val percentage: Int) : PaymentDetailsEvent()
    data class MonthsChanged(val months: Int) : PaymentDetailsEvent()
}
