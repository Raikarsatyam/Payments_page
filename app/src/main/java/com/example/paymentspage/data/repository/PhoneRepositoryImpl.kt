package com.example.paymentspage.data.repository

import com.example.paymentspage.domain.model.Phone
import com.example.paymentspage.domain.repository.PhoneRepository

class PhoneRepositoryImpl : PhoneRepository {
    override fun getPhones(): List<Phone> {
        return listOf(
            Phone("Infinix Smart 9 (3+64)", 9999.0),
            Phone("Infinix Smart 9 HD (4+64)", 10299.0),
            Phone("Infinix Smart 9 (4+128)", 11999.0),
            Phone("Infinix Smart 8 (4+64)", 10499.0),
            Phone("Infinix Hot 30i (4+64)", 10499.0)
        )
    }
}
