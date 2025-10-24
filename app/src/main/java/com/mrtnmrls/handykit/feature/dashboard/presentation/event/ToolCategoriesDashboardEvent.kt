package com.mrtnmrls.handykit.feature.dashboard.presentation.event

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory

sealed interface ToolCategoriesDashboardEvent {
    data object LoadCategories: ToolCategoriesDashboardEvent
    data class OnCategoryClick(val category: ToolCategory): ToolCategoriesDashboardEvent
    data object ResetEffect: ToolCategoriesDashboardEvent
}