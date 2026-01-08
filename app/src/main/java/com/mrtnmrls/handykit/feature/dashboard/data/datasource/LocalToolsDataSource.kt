package com.mrtnmrls.handykit.feature.dashboard.data.datasource

import com.mrtnmrls.handykit.R
import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategoryType
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolId
import javax.inject.Inject

class LocalToolsDataSource @Inject constructor() {

    private val _favoriteTools = mutableSetOf<String>()

    fun getAllTools(): List<Tool> {
        return listOf(
            Tool(
                id = ToolId.LIGHT_METER.id,
                name = R.string.tool_light_meter_title,
                description = R.string.tool_light_meter_description,
                icon = "light_bulb",
                category = ToolCategoryType.SENSOR
            ),
            Tool(
                id = ToolId.TEMPERATURE_CONVERTER.id,
                name = R.string.tool_temperature_converter_title,
                description = R.string.tool_temperature_converter_description,
                icon = "thermostat",
                category = ToolCategoryType.CALCULATOR
            ),
            Tool(
                id = ToolId.DICE.id,
                name = R.string.tool_dice_title,
                description = R.string.tool_dice_description,
                icon = "dice",
                category = ToolCategoryType.RAFFLE
            )
        )
    }

    fun getFavoriteTools(): List<String> = _favoriteTools.toList()

    fun toggleFavorite(toolId: String) {
        if (_favoriteTools.contains(toolId)) {
            _favoriteTools.remove(toolId)
        } else {
            _favoriteTools.add(toolId)
        }
    }
}