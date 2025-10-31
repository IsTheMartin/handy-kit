package com.mrtnmrls.handykit.feature.temperature_converter.domain.model

data class Temperature(
    val value: Double,
    val unit: TemperatureUnit
)

enum class TemperatureUnit {
    CELSIUS, FAHRENHEIT, KELVIN
}
