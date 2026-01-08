package com.mrtnmrls.handykit.feature.dice.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mrtnmrls.handykit.feature.dice.domain.usecase.RollDiceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DiceViewModel @Inject constructor(
    private val rollDiceUseCase: RollDiceUseCase
) : ViewModel() {

    private var _state = MutableStateFlow(DiceState())
    val state = _state.asStateFlow()

    init {
        setIdleDice()
    }

    fun dispatchIntent(intent: DiceIntent) {
        when (intent) {
            DiceIntent.OnRoll -> rollDice()
            DiceIntent.OnIdle -> setIdleDice()
        }
    }

    private fun setIdleDice() {
        val currentState = _state.value.uiState
        val lastDiceValue = if (currentState is DiceUiState.RollingDice) {
            currentState.diceValues.last()
        } else {
            getRandomDiceNumber()
        }
        _state.update { it.copy(uiState = DiceUiState.Idle(diceValue = lastDiceValue)) }
    }

    private fun rollDice() {
        println("Rolling dice")
        val currentState = _state.value.uiState
        if (currentState is DiceUiState.Idle) {
            val diceValues = rollDiceUseCase(lastValue = currentState.diceValue)
            _state.update { it.copy(uiState = DiceUiState.RollingDice(diceValues)) }
        }
    }

    private fun getRandomDiceNumber() = (1..6).random()

}