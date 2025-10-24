package com.mrtnmrls.handykit.feature.light_meter.presentation

import com.mrtnmrls.handykit.feature.dashboard.domain.model.Tool
import com.mrtnmrls.handykit.feature.light_meter.domain.model.LightReading

data class LightMeterState(
    val toolDetails: Tool? = null,
    val uiState: LightMeterUiState = LightMeterUiState.Loading
)

sealed interface LightMeterUiState {
    object Loading : LightMeterUiState
    object SensorNotAvailable : LightMeterUiState
    data class Success(val reading: LightReading) : LightMeterUiState
    data class Error(val message: String) : LightMeterUiState
}
