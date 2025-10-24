package com.mrtnmrls.handykit.core.di

import android.content.Context
import com.mrtnmrls.handykit.feature.light_meter.data.repository.LightSensorRepositoryImpl
import com.mrtnmrls.handykit.feature.light_meter.domain.repository.LightSensorRepository
import com.mrtnmrls.handykit.feature.light_meter.domain.usecase.CheckLightSensorAvailabilityUseCase
import com.mrtnmrls.handykit.feature.light_meter.domain.usecase.ObserveLightSensorUseCase
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LightMeterModule {
    @Provides
    @Singleton
    fun provideLightSensorRepository(
        @ApplicationContext context: Context
    ): LightSensorRepository = LightSensorRepositoryImpl(context)
}