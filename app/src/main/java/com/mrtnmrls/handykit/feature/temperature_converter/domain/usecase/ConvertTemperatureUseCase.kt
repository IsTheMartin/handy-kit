package com.mrtnmrls.handykit.feature.temperature_converter.domain.usecase

import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.Temperature
import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.TemperatureUnit
import com.mrtnmrls.handykit.feature.temperature_converter.domain.repository.TemperatureRepository
import javax.inject.Inject

class ConvertTemperatureUseCase @Inject constructor(
    private val repository: TemperatureRepository
) {
    operator fun invoke(temperature: Temperature, targetUnit: TemperatureUnit): Temperature {
        return repository.convert(temperature, targetUnit)
    }
}