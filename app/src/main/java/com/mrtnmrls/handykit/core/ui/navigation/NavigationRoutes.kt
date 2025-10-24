package com.mrtnmrls.handykit.core.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface NavigationRoutes {
    @Serializable
    object ToolCategoriesDashboard : NavigationRoutes

    @Serializable
    data class ToolsDashboard(val toolCategoryId: String) : NavigationRoutes

    @Serializable
    data object ToolUnderConstruction : NavigationRoutes

    @Serializable
    data class LightMeter(val toolId: String) : NavigationRoutes

    companion object {
        fun getToolRouteById(id: String): NavigationRoutes =
            when (id) {
                "light_meter" -> LightMeter(toolId = id)
                else -> ToolUnderConstruction
            }
    }
}

