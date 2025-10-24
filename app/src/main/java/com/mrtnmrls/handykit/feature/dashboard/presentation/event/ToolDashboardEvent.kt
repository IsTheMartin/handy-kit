package com.mrtnmrls.handykit.feature.dashboard.presentation.event

sealed interface ToolDashboardEvent {
    object LoadTools : ToolDashboardEvent
    object ResetEffect : ToolDashboardEvent
    data class OnToolClick(val toolId: String): ToolDashboardEvent
}