package com.mrtnmrls.handykit.feature.bubble_level.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mrtnmrls.handykit.core.exception.SensorNotAvailableException
import com.mrtnmrls.handykit.feature.bubble_level.domain.usecase.GetLevelDataUseCase
import com.mrtnmrls.handykit.feature.bubble_level.presentation.event.BubbleLevelEvent
import com.mrtnmrls.handykit.feature.bubble_level.presentation.state.BubbleLevelUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BubbleLevelViewModel @Inject constructor(
    private val getLevelDataUseCase: GetLevelDataUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(BubbleLevelUiState())
    val uiState: StateFlow<BubbleLevelUiState> = _uiState.asStateFlow()

    private var measurementJob: Job? = null

    fun onEvent(event: BubbleLevelEvent) {
        when (event) {
            is BubbleLevelEvent.StartMeasurement -> startMeasurement()
        }
    }

    private fun startMeasurement() {
        measurementJob?.cancel()

        measurementJob = viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isListening = true,
                error = null
            )

            try {
                getLevelDataUseCase().collect { levelData ->
                    _uiState.value = _uiState.value.copy(
                        levelData = levelData,
                        error = null
                    )
                }
            } catch (e: SensorNotAvailableException) {
                _uiState.value = _uiState.value.copy(
                    isListening = false,
                    error = e.message
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isListening = false,
                    error = "Error reading sensor: ${e.message}"
                )
            }
        }
    }
}