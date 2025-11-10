package com.example.paymentspage.domain.repository

import com.example.paymentspage.domain.model.Phone

interface PhoneRepository {
    fun getPhones(): List<Phone>
}
