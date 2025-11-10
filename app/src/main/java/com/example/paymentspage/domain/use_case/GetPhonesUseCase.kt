package com.example.paymentspage.domain.use_case

import com.example.paymentspage.domain.model.Phone
import com.example.paymentspage.domain.repository.PhoneRepository

/**
 * Use case for retrieving the list of available phones.
 */
class GetPhonesUseCase(
    private val repository: PhoneRepository
) {
    /**
     * Retrieves the list of available phones from the repository.
     *
     * @return List of Phone objects available for purchase
     */
    operator fun invoke(): List<Phone> {
        return repository.getPhones()
    }
}
