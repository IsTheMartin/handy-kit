package com.mrtnmrls.handykit.feature.dashboard.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolId
import com.mrtnmrls.handykit.feature.dashboard.domain.usecase.GetToolCategoryByIdUseCase
import com.mrtnmrls.handykit.feature.dashboard.domain.usecase.GetToolsByCategoryUseCase
import com.mrtnmrls.handykit.feature.dashboard.domain.usecase.GetToolsUseCase
import com.mrtnmrls.handykit.feature.dashboard.presentation.effect.ToolsDashboardEffect
import com.mrtnmrls.handykit.feature.dashboard.presentation.event.ToolDashboardEvent
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolsDashboardState
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolsDashboardUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ToolsDashboardViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getToolCategoryByIdUseCase: GetToolCategoryByIdUseCase,
    private val getToolsByCategoryUseCase: GetToolsByCategoryUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ToolsDashboardState())
    val state: StateFlow<ToolsDashboardState> = _state.asStateFlow()

    init {
        updateToolCategory(savedStateHandle.get<String>("toolCategoryId").orEmpty())
        loadTools()
    }

    fun onEvent(event: ToolDashboardEvent) {
        when (event) {
            ToolDashboardEvent.LoadTools -> loadTools()
            ToolDashboardEvent.ResetEffect -> resetEffect()
            is ToolDashboardEvent.OnToolClick -> onToolClick(event.toolId)
        }
    }

    private fun updateToolCategory(toolCategoryId: String) {
        if (toolCategoryId.isEmpty()) {
            _state.update { it.copy(uiState = ToolsDashboardUiState.Error("Invalid tool category ID")) }
            return
        }

        val toolCategory = getToolCategoryByIdUseCase(toolCategoryId)
        _state.update { it.copy(toolCategory = toolCategory) }
    }

    private fun loadTools() {
        viewModelScope.launch {
            val toolCategory = state.value.toolCategory
            if (toolCategory != null) {
                val tools = getToolsByCategoryUseCase(toolCategory.id)
                _state.update { it.copy(uiState = ToolsDashboardUiState.SuccessfulContent(tools)) }
            }
        }
    }

    private fun onToolClick(toolId: String) {
        _state.update { it.copy(effect = ToolsDashboardEffect.NavigateToTool(toolId)) }
    }

    private fun resetEffect() {
        _state.update { it.copy(effect = ToolsDashboardEffect.NoOp) }
    }
}