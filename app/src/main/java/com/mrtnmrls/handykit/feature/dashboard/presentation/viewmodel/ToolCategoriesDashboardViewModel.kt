package com.mrtnmrls.handykit.feature.dashboard.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.mrtnmrls.handykit.feature.dashboard.domain.model.ToolCategory
import com.mrtnmrls.handykit.feature.dashboard.domain.usecase.GetToolCategoriesUseCase
import com.mrtnmrls.handykit.feature.dashboard.presentation.effect.ToolCategoriesDashboardEffect
import com.mrtnmrls.handykit.feature.dashboard.presentation.event.ToolCategoriesDashboardEvent
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolCategoriesDashboardState
import com.mrtnmrls.handykit.feature.dashboard.presentation.state.ToolCategoriesDashboardUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ToolCategoriesDashboardViewModel @Inject constructor(
    private val getToolCategoriesUseCase: GetToolCategoriesUseCase
): ViewModel() {

    private val _state = MutableStateFlow(ToolCategoriesDashboardState())
    val state: StateFlow<ToolCategoriesDashboardState> = _state.asStateFlow()

    fun onEvent(event: ToolCategoriesDashboardEvent) {
        when(event) {
            ToolCategoriesDashboardEvent.LoadCategories -> loadCategories()
            ToolCategoriesDashboardEvent.ResetEffect -> resetEffect()
            is ToolCategoriesDashboardEvent.OnCategoryClick -> navigateToToolCategory(event.category)
        }
    }

    private fun loadCategories() {
        val toolCategories = getToolCategoriesUseCase()
        _state.update {
            it.copy(
                uiState = ToolCategoriesDashboardUiState.Success(toolCategories)
            )
        }
    }

    private fun resetEffect() {
        _state.update {
            it.copy(
                effect = ToolCategoriesDashboardEffect.NoOp
            )
        }
    }

    private fun navigateToToolCategory(toolCategory: ToolCategory) {
        _state.update {
            it.copy(
                effect = ToolCategoriesDashboardEffect.OnToolCategoryClick(toolCategory)
            )
        }
    }

}