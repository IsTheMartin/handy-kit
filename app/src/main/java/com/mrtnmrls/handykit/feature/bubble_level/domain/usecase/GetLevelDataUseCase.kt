package com.mrtnmrls.handykit.feature.bubble_level.domain.usecase

import com.mrtnmrls.handykit.feature.bubble_level.domain.model.LevelData
import com.mrtnmrls.handykit.feature.bubble_level.domain.repository.SensorRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLevelDataUseCase @Inject constructor(
    private val repository: SensorRepository
) {
    operator fun invoke(): Flow<LevelData> = repository.getLevelData()
}