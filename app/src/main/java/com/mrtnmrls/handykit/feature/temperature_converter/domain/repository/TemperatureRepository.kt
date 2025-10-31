package com.mrtnmrls.handykit.feature.temperature_converter.domain.repository

import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.Temperature
import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.TemperatureUnit

interface TemperatureRepository {
    fun convert(temperature: Temperature, targetUnit: TemperatureUnit): Temperature
}