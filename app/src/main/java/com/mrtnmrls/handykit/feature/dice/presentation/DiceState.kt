package com.mrtnmrls.handykit.feature.dice.presentation

data class DiceState(
    val uiState: DiceUiState = DiceUiState.Loading
)

sealed interface DiceUiState {
    data object Loading: DiceUiState
    data class Idle(val diceValue: Int): DiceUiState
    data class RollingDice(val diceValues: List<Int>): DiceUiState
}

sealed interface DiceIntent {
    data object OnRoll: DiceIntent
    data object OnIdle: DiceIntent
}