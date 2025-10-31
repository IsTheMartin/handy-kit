package com.mrtnmrls.handykit.feature.temperature_converter.presentation

import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.TemperatureUnit

data class TemperatureConverterState(
    val toolDetails: Tool? = null,
    val inputValue: String = "",
    val inputUnit: TemperatureUnit = TemperatureUnit.CELSIUS,
    val outputUnit: TemperatureUnit = TemperatureUnit.FAHRENHEIT,
    val result: Double? = null
)