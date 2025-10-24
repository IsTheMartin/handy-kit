package com.mrtnmrls.handykit.feature.dashboard.data.repository

import com.mrtnmrls.handykit.feature.dashboard.data.datasource.LocalToolCategoriesDataSource
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolCategoriesRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ToolCategoriesRepositoryImpl @Inject constructor(
    private val localDataSource: LocalToolCategoriesDataSource
) : ToolCategoriesRepository {
    override fun getAllToolCategories(): List<ToolCategory> {
        return localDataSource.getAllCategories()
    }

    override fun getToolCategoryById(id: String): ToolCategory {
        return localDataSource
            .getAllCategories()
            .first { it.id == id }
    }
}