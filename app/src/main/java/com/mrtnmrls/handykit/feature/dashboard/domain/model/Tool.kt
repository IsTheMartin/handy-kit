package com.mrtnmrls.handykit.feature.dashboard.domain.model

data class Tool(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val route: String,
    val category: ToolCategoryType,
    val isEnabled: Boolean = true
)
