package com.mrtnmrls.handykit.feature.dashboard.domain.model

import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable

@Immutable
data class Tool(
    val id: String,
    @StringRes val name: Int,
    @StringRes val description: Int,
    val icon: String,
    val route: String,
    val category: ToolCategoryType,
    val isEnabled: Boolean = true
)

enum class ToolId(val id: String) {
    LIGHT_METER("light_meter"),
    TEMPERATURE_CONVERTER("temperature_converter"),
}
