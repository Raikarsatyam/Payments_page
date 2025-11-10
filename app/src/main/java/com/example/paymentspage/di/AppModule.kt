package com.example.paymentspage.di

import com.example.paymentspage.data.repository.PhoneRepositoryImpl
import com.example.paymentspage.domain.repository.PhoneRepository
import com.example.paymentspage.domain.use_case.CalculatePaymentUseCase
import com.example.paymentspage.domain.use_case.GetPhonesUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePhoneRepository(): PhoneRepository {
        return PhoneRepositoryImpl()
    }

    @Provides
    @Singleton
    fun provideGetPhonesUseCase(phoneRepository: PhoneRepository): GetPhonesUseCase {
        return GetPhonesUseCase(phoneRepository)
    }

    @Provides
    @Singleton
    fun provideCalculatePaymentUseCase(): CalculatePaymentUseCase {
        return CalculatePaymentUseCase()
    }
}
