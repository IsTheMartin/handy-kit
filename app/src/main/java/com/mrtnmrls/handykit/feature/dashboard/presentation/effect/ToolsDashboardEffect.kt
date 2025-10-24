package com.mrtnmrls.handykit.feature.dashboard.presentation.effect

interface ToolsDashboardEffect {
    data object NoOp: ToolsDashboardEffect
    data class NavigateToTool(val toolId: String) : ToolsDashboardEffect
}
