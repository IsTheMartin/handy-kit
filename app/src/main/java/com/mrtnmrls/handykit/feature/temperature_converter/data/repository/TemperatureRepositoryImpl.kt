package com.mrtnmrls.handykit.feature.temperature_converter.data.repository

import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.Temperature
import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.TemperatureUnit
import com.mrtnmrls.handykit.feature.temperature_converter.domain.repository.TemperatureRepository

class TemperatureRepositoryImpl: TemperatureRepository {
    override fun convert(temperature: Temperature, targetUnit: TemperatureUnit): Temperature {
        if (temperature.unit == targetUnit) return temperature

        val celsius = when (temperature.unit) {
            TemperatureUnit.CELSIUS -> temperature.value
            TemperatureUnit.FAHRENHEIT -> (temperature.value - 32) * 5 / 9
            TemperatureUnit.KELVIN -> temperature.value - 273.15
        }

        val result = when (targetUnit) {
            TemperatureUnit.CELSIUS -> celsius
            TemperatureUnit.FAHRENHEIT -> celsius * 9 / 5 + 32
            TemperatureUnit.KELVIN -> celsius + 273.15
        }

        return Temperature(result, targetUnit)
    }
}