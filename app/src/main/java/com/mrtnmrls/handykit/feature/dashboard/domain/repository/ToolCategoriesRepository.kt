package com.mrtnmrls.handykit.feature.dashboard.domain.repository

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory

interface ToolCategoriesRepository {
    fun getAllToolCategories(): List<ToolCategory>
    fun getToolCategoryById(id: String): ToolCategory
}