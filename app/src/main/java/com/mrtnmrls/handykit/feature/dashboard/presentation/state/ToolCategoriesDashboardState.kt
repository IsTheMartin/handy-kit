package com.mrtnmrls.handykit.feature.dashboard.presentation.state

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.presentation.effect.ToolCategoriesDashboardEffect

data class ToolCategoriesDashboardState(
    val uiState: ToolCategoriesDashboardUiState = ToolCategoriesDashboardUiState.Loading,
    val effect: ToolCategoriesDashboardEffect = ToolCategoriesDashboardEffect.NoOp
)

sealed interface ToolCategoriesDashboardUiState {
    data class Success(val toolCategories: List<ToolCategory>) : ToolCategoriesDashboardUiState
    data class Error(val message: String) : ToolCategoriesDashboardUiState
    object Loading : ToolCategoriesDashboardUiState
}
