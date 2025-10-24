package com.mrtnmrls.handykit.feature.bubble_level.presentation.event

sealed class BubbleLevelEvent {
    data object StartMeasurement : BubbleLevelEvent()
}