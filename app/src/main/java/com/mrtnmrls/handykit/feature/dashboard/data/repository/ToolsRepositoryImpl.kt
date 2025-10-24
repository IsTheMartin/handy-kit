package com.mrtnmrls.handykit.feature.dashboard.data.repository

import com.mrtnmrls.handykit.feature.dashboard.data.datasource.LocalToolsDataSource
import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.dashboard.domain.repository.ToolsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ToolsRepositoryImpl @Inject constructor(
    private val localDataSource: LocalToolsDataSource
) : ToolsRepository {

    override suspend fun getAllTools(): List<Tool> {
        return withContext(Dispatchers.IO) {
            localDataSource.getAllTools()
        }
    }

    override suspend fun getToolsByCategory(categoryId: String): List<Tool> {
        return withContext(Dispatchers.IO) {
            localDataSource.getAllTools()
                .filter {
                    it.category.value == categoryId
                }
        }
    }

    override suspend fun getFavoriteTools(): List<Tool> {
        return withContext(Dispatchers.IO) {
            val favoriteIds = localDataSource.getFavoriteTools()
            localDataSource.getAllTools().filter { it.id in favoriteIds }
        }
    }

    override suspend fun toggleFavorite(toolId: String) {
        return withContext(Dispatchers.IO) {
            localDataSource.toggleFavorite(toolId)
        }
    }

    override suspend fun getToolById(toolId: String): Tool? {
        return withContext(Dispatchers.IO) {
            localDataSource.getAllTools().find { it.id == toolId }
        }
    }
}