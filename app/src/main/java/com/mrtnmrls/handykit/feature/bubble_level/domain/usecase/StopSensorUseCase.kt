package com.mrtnmrls.handykit.feature.bubble_level.domain.usecase

import com.mrtnmrls.handykit.feature.bubble_level.domain.repository.SensorRepository
import javax.inject.Inject

class StopSensorUseCase @Inject constructor(
    private val repository: SensorRepository
) {
    operator fun invoke() = repository.stopListening()
}