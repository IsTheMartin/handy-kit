package com.mrtnmrls.handykit.feature.dashboard.domain.model

data class ToolCategory(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val type: ToolCategoryType
)

enum class ToolCategoryType(val value: String) {
    SENSOR("sensors"),
    CALCULATOR("calculators"),
    RAFFLE("raffle");
}