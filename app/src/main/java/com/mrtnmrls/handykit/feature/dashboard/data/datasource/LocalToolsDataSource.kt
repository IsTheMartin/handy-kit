package com.mrtnmrls.handykit.feature.dashboard.data.datasource

import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategoryType
import javax.inject.Inject

class LocalToolsDataSource @Inject constructor() {

    private val _favoriteTools = mutableSetOf<String>()

    fun getAllTools(): List<Tool> {
        return listOf(
            Tool(
                id = "bubble_level",
                name = "Nivel de Burbuja",
                description = "Nivel digital con acelerómetro",
                icon = "level",
                route = "bubble_level",
                category = ToolCategoryType.SENSOR
            ),
            Tool(
                id = "light_meter",
                name = "Medidor de Luz",
                description = "Mide la intensidad lumínica",
                icon = "light_bulb",
                route = "light_meter",
                category = ToolCategoryType.SENSOR
            ),
            Tool(
                id = "temperature_converter",
                name = "Conversor Temperatura",
                description = "Convierte entre C°, F° y K",
                icon = "thermostat",
                route = "temperature_converter",
                category = ToolCategoryType.CALCULATOR
            ),
            /*Tool(
                id = "qr_reader",
                name = "Lector QR",
                description = "Escanea códigos QR y barras",
                icon = "qr_code_scanner",
                route = "qr_reader",
                category = ToolCategory.UTILITIES
            )*/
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