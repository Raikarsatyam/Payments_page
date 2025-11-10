package com.example.paymentspage.presentation.phoneselection

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.paymentspage.domain.model.Phone
import com.example.paymentspage.domain.use_case.GetPhonesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PhoneSelectionViewModel @Inject constructor(
    private val getPhonesUseCase: GetPhonesUseCase
) : ViewModel() {

    private val _state = mutableStateOf(PhoneSelectionState())
    val state: State<PhoneSelectionState> = _state

    init {
        getPhones()
    }

    private fun getPhones() {
        _state.value = PhoneSelectionState(phones = getPhonesUseCase())
    }
}

data class PhoneSelectionState(
    val phones: List<Phone> = emptyList(),
    val selectedPhone: Phone? = null
)
