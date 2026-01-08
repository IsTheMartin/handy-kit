package com.mrtnmrls.handykit.core.ui.navigation

import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolId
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

    @Serializable
    data class TemperatureConverter(val toolId: String) : NavigationRoutes

    @Serializable
    data class Dice(val toolId: String) : NavigationRoutes

    companion object {
        private val toolRoutes = mapOf(
            ToolId.LIGHT_METER.id to { id: String -> LightMeter(toolId = id) },
            ToolId.TEMPERATURE_CONVERTER.id to { id: String -> TemperatureConverter(toolId = id) },
            ToolId.DICE.id to { id: String -> Dice(toolId = id) }
        )

        fun getToolRouteById(id: String): NavigationRoutes {
            return toolRoutes[id]?.invoke(id) ?: ToolUnderConstruction
        }
    }
}
