package com.mrtnmrls.handykit.core.di

import com.mrtnmrls.handykit.feature.dashboard.data.repository.ToolCategoriesRepositoryImpl
import com.mrtnmrls.handykit.feature.dashboard.data.repository.ToolsRepositoryImpl
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolCategoriesRepository
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolsRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DashboardModule {

    @Provides
    @Singleton
    fun provideToolsRepository(
        toolsRepositoryImpl: ToolsRepositoryImpl
    ): ToolsRepository {
        return toolsRepositoryImpl
    }

    @Provides
    @Singleton
    fun provideToolCategoriesRepository(
        toolCategoriesRepositoryImpl: ToolCategoriesRepositoryImpl
    ): ToolCategoriesRepository {
        return toolCategoriesRepositoryImpl
    }
}