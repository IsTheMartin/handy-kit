package com.mrtnmrls.handykit.feature.bubble_level.domain.usecase

import com.mrtnmrls.handykit.feature.bubble_level.domain.repository.SensorRepository
import javax.inject.Inject

class StartSensorUseCase @Inject constructor(
    private val sensorRepository: SensorRepository
) {
    operator fun invoke() = sensorRepository.startListening()
}