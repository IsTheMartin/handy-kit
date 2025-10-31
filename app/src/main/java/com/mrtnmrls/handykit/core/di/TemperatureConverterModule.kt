package com.mrtnmrls.handykit.core.di

import com.mrtnmrls.handykit.feature.temperature_converter.data.repository.TemperatureRepositoryImpl
import com.mrtnmrls.handykit.feature.temperature_converter.domain.repository.TemperatureRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TemperatureConverterModule {
    @Provides
    @Singleton
    fun provideTemperatureRepository(): TemperatureRepository {
        return TemperatureRepositoryImpl()
    }
}