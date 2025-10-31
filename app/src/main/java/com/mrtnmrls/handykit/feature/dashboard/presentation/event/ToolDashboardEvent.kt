package com.mrtnmrls.handykit.feature.dashboard.presentation.event

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolId

sealed interface ToolDashboardEvent {
    object LoadTools : ToolDashboardEvent
    object ResetEffect : ToolDashboardEvent
    data class OnToolClick(val toolId: String): ToolDashboardEvent
}