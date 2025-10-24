package com.mrtnmrls.handykit.feature.dashboard.presentation.effect

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory

interface ToolCategoriesDashboardEffect {
    data object NoOp: ToolCategoriesDashboardEffect
    data class OnToolCategoryClick(val toolCategory: ToolCategory): ToolCategoriesDashboardEffect
}