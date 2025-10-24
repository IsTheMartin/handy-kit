package com.mrtnmrls.handykit.feature.dashboard.domain.repository

import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool

interface ToolsRepository {
    suspend fun getAllTools(): List<Tool>
    suspend fun getToolsByCategory(categoryId: String): List<Tool>
    suspend fun getFavoriteTools(): List<Tool>
    suspend fun toggleFavorite(toolId: String)

    suspend fun getToolById(toolId: String): Tool?
}