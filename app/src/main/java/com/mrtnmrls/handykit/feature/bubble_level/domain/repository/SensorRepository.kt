package com.mrtnmrls.handykit.feature.bubble_level.domain.repository

import com.mrtnmrls.handykit.feature.bubble_level.domain.model.LevelData
import kotlinx.coroutines.flow.Flow

interface SensorRepository {
    fun getLevelData(): Flow<LevelData>
    fun startListening()
    fun stopListening()
}