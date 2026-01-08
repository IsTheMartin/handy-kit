package com.mrtnmrls.handykit.feature.dice.presentation

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun DiceScreen(
    modifier: Modifier = Modifier,
    viewModel: DiceViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent),
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        DiceContent(
            modifier = Modifier.padding(paddingValues),
            state = state,
            onRollDice = {
                viewModel.dispatchIntent(DiceIntent.OnRoll)
            },
            onIdleDice = {
                viewModel.dispatchIntent(DiceIntent.OnIdle)
            }
        )
    }
}

@Composable
private fun DiceContent(
    modifier: Modifier = Modifier,
    state: DiceState,
    onRollDice: () -> Unit = {},
    onIdleDice: () -> Unit = {}
) {
    when (val uiState = state.uiState) {
        is DiceUiState.Loading -> Unit

        is DiceUiState.Idle -> {
            IdleDiceContent(
                diceValue = uiState.diceValue,
                onClick = onRollDice
            )
        }

        is DiceUiState.RollingDice -> {
            RollingDiceContent(
                modifier = Modifier,
                state = uiState,
                onClick = onRollDice,
                onIdle = onIdleDice
            )
        }
    }
}

@Composable
private fun IdleDiceContent(
    diceValue: Int,
    onClick: () -> Unit
) {
    DiceAnimation(
        modifier = Modifier,
        currentNumber = 1,
        onClick = onClick,
        isRolling = false,
        diceValue
    )
}

@Composable
private fun RollingDiceContent(
    modifier: Modifier = Modifier,
    state: DiceUiState.RollingDice,
    onClick: () -> Unit,
    onIdle:() -> Unit
) {
    key(state.diceValues) {
        var currentNumber by remember { mutableIntStateOf(1) }
        var isRolling by remember { mutableStateOf(false) }

        LaunchedEffect(Unit) {
            while (currentNumber < state.diceValues.size) {
                isRolling = true
                delay(700)
                currentNumber++
            }
            delay(700)
            onIdle()
            isRolling = false
        }

        DiceAnimation(
            currentNumber = currentNumber,
            diceValues = state.diceValues.toIntArray(),
            modifier = modifier,
            onClick = onClick,
            isRolling = isRolling
        )
    }
}

@Composable
private fun DiceAnimation(
    modifier: Modifier = Modifier,
    currentNumber: Int,
    onClick: () -> Unit,
    isRolling: Boolean = false,
    vararg diceValues: Int
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable(
                enabled = !isRolling,
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {

        AnimatedContent(
            targetState = currentNumber,
            transitionSpec = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(200)
                ) togetherWith
                        slideOutHorizontally(
                            targetOffsetX = { fullWidth -> -fullWidth },
                            animationSpec = tween(200)
                        )
            },
            label = "slide_animation"
        ) { targetNumber ->
            NumberScreen(number = diceValues[targetNumber - 1])
        }
    }
}

@Composable
fun NumberScreen(number: Int) {
    val colors = listOf(
        Color(0xFF6200EE),
        Color(0xFF3700B3),
        Color(0xFFFF6B6B),
        Color(0xFF45B7D1),
        Color(0xFFF7DC6F),
        Color(0xFFBB8FCE)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors[(number - 1) % colors.size]),
        contentAlignment = Alignment.Center
    ) {
        DiceFace(
            number = number,
            modifier = Modifier.size(240.dp)
        )
    }
}

@Composable
fun DiceFace(
    number: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(16.dp)
    ) {
        when (number) {
            1 -> DiceDots1()
            2 -> DiceDots2()
            3 -> DiceDots3()
            4 -> DiceDots4()
            5 -> DiceDots5()
            6 -> DiceDots6()
            else -> DiceDots1() // Default
        }
    }
}

@Composable
private fun BoxScope.DiceDots1() {
    DiceDot(Alignment.Center)
}

@Composable
private fun BoxScope.DiceDots2() {
    DiceDot(Alignment.TopStart)
    DiceDot(Alignment.BottomEnd)
}

@Composable
private fun BoxScope.DiceDots3() {
    DiceDot(Alignment.TopStart)
    DiceDot(Alignment.Center)
    DiceDot(Alignment.BottomEnd)
}

@Composable
private fun BoxScope.DiceDots4() {
    DiceDot(Alignment.TopStart)
    DiceDot(Alignment.TopEnd)
    DiceDot(Alignment.BottomStart)
    DiceDot(Alignment.BottomEnd)
}

@Composable
private fun BoxScope.DiceDots5() {
    DiceDot(Alignment.TopStart)
    DiceDot(Alignment.TopEnd)
    DiceDot(Alignment.Center)
    DiceDot(Alignment.BottomStart)
    DiceDot(Alignment.BottomEnd)
}

@Composable
private fun BoxScope.DiceDots6() {
    DiceDot(Alignment.TopStart)
    DiceDot(Alignment.TopEnd)
    DiceDot(Alignment.CenterStart)
    DiceDot(Alignment.CenterEnd)
    DiceDot(Alignment.BottomStart)
    DiceDot(Alignment.BottomEnd)
}

@Composable
private fun BoxScope.DiceDot(
    alignment: Alignment,
    color: Color = Color.White,
    size: Dp = 48.dp
) {
    Box(
        modifier = Modifier
            .size(size)
            .align(alignment)
            .background(
                color = color,
                shape = CircleShape
            )
    )
}