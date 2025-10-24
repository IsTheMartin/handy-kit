package com.mrtnmrls.handykit.feature.light_meter.domain.usecase

import com.mrtnmrls.handykit.feature.light_meter.domain.repository.LightSensorRepository
import javax.inject.Inject

class ObserveLightSensorUseCase @Inject constructor(
    private val repository: LightSensorRepository
) {

    operator fun invoke() = repository.observeLightSensor()

}