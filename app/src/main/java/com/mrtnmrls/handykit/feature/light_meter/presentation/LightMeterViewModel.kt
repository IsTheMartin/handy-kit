package com.mrtnmrls.handykit.feature.light_meter.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mrtnmrls.handykit.feature.dashboard.domain.usecase.GetToolByIdUseCase
import com.mrtnmrls.handykit.feature.light_meter.domain.usecase.CheckLightSensorAvailabilityUseCase
import com.mrtnmrls.handykit.feature.light_meter.domain.usecase.ObserveLightSensorUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LightMeterViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val observeLightSensorUseCase: ObserveLightSensorUseCase,
    private val checkSensorAvailabilityUseCase: CheckLightSensorAvailabilityUseCase,
    private val getToolByIdUseCase: GetToolByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(LightMeterState())
    val state = _state.asStateFlow()

    init {
        val toolId = savedStateHandle.get<String>("toolId")
        if (toolId != null) {
            getToolDetails(toolId)
        }
    }

    private fun getToolDetails(toolId: String) {
        viewModelScope.launch {
            val toolDetails = getToolByIdUseCase(toolId)
            _state.update { it.copy(toolDetails = toolDetails) }
        }
    }

    fun checkLightSensor() {
        if (!checkSensorAvailabilityUseCase()) {
            _state.update { it.copy(uiState = LightMeterUiState.SensorNotAvailable) }
            return
        }
        observeLightSensor()
    }

    private fun observeLightSensor() {
        viewModelScope.launch {
            observeLightSensorUseCase()
                .catch { error ->
                    _state.update { it.copy(uiState = LightMeterUiState.Error(error.message.orEmpty())) }
                }
                .collect { reading ->
                    _state.update { it.copy(uiState = LightMeterUiState.Success(reading)) }
                }
        }
    }

}