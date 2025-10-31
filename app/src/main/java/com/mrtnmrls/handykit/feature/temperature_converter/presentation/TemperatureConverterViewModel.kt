package com.mrtnmrls.handykit.feature.temperature_converter.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mrtnmrls.handykit.feature.dashboard.domain.usecase.GetToolByIdUseCase
import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.Temperature
import com.mrtnmrls.handykit.feature.temperature_converter.domain.model.TemperatureUnit
import com.mrtnmrls.handykit.feature.temperature_converter.domain.usecase.ConvertTemperatureUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TemperatureConverterViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getToolByIdUseCase: GetToolByIdUseCase,
    private val convertTemperatureUseCase: ConvertTemperatureUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(TemperatureConverterState())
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

    fun onInputValueChange(value: String) {
        _state.update { it.copy(inputValue = value) }
        calculateResult()
    }

    fun onInputUnitChange(unit: TemperatureUnit) {
        _state.update { it.copy(inputUnit = unit) }
        calculateResult()
    }

    fun onOutputUnitChange(unit: TemperatureUnit) {
        _state.update { it.copy(outputUnit = unit) }
        calculateResult()
    }

    fun swapUnits() {
        _state.update {
            it.copy(
                inputUnit = state.value.outputUnit,
                outputUnit = state.value.inputUnit
            )
        }
        calculateResult()
    }

    private fun calculateResult() {
        val input = _state.value.inputValue.toDoubleOrNull() ?: run {
            _state.update { it.copy(result = null) }
            return
        }

        val temperature = Temperature(input, _state.value.inputUnit)
        val converted = convertTemperatureUseCase(
            temperature = temperature,
            targetUnit = _state.value.outputUnit
        )
        _state.update { it.copy(result = converted.value) }
    }

}