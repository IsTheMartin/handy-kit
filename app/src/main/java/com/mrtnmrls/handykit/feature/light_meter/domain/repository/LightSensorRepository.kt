package com.mrtnmrls.handykit.feature.light_meter.domain.repository

import com.mrtnmrls.handykit.feature.light_meter.domain.model.LightReading
import kotlinx.coroutines.flow.Flow

interface LightSensorRepository {
    fun observeLightSensor(): Flow<LightReading>
    fun isAvailable(): Boolean
}