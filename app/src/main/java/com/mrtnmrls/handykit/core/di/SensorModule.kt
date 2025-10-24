package com.mrtnmrls.handykit.core.di

import android.content.Context
import com.mrtnmrls.handykit.feature.bubble_level.data.repository.SensorRepositoryImpl
import com.mrtnmrls.handykit.feature.bubble_level.domain.repository.SensorRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SensorModule {

    @Provides
    @Singleton
    fun provideSensorRepository(
        @ApplicationContext context: Context
    ): SensorRepository {
        return SensorRepositoryImpl(context)
    }
}