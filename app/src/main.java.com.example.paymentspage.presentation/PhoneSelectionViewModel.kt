package com.example.paymentspage.presentation

import androidx.lifecycle.ViewModel
import com.example.paymentspage.data.model.Phone
import com.example.paymentspage.domain.usecase.GetPhonesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class PhoneSelectionViewModel(private val getPhonesUseCase: GetPhonesUseCase) : ViewModel() {

    private val _phones = MutableStateFlow<List<Phone>>(emptyList())
    val phones: StateFlow<List<Phone>> = _phones

    init {
        _phones.value = getPhonesUseCase()
    }
}
