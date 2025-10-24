package com.mrtnmrls.handykit.feature.bubble_level.presentation.state

import com.mrtnmrls.handykit.feature.bubble_level.domain.model.LevelData

data class BubbleLevelUiState(
    val levelData: LevelData? = null,
    val isListening: Boolean = false,
    val error: String? = null,
    val isCalibrated: Boolean = false
)