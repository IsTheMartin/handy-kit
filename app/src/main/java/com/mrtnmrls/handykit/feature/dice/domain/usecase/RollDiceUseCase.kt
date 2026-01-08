package com.mrtnmrls.handykit.feature.dice.domain.usecase

import javax.inject.Inject

class RollDiceUseCase @Inject constructor(){

    operator fun invoke(lastValue: Int): List<Int> {
        return buildList {
            add(lastValue)
            repeat(MAX_NUMBERS) {
                add((1..6).random())
            }
        }
    }

    companion object {
        private const val MAX_NUMBERS = 5
    }
}
