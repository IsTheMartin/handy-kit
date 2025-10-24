package com.mrtnmrls.handykit.feature.dashboard.presentation.state

import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.presentation.effect.ToolsDashboardEffect

data class ToolsDashboardState(
    val uiState: ToolsDashboardUiState = ToolsDashboardUiState.Loading,
    val toolCategory: ToolCategory? = null,
    val effect: ToolsDashboardEffect = ToolsDashboardEffect.NoOp
)

sealed interface ToolsDashboardUiState {
    data object Loading: ToolsDashboardUiState
    data class Error(val message: String): ToolsDashboardUiState
    data class SuccessfulContent(val tools: List<Tool>): ToolsDashboardUiState
}
