package com.mrtnmrls.handykit.feature.light_meter.presentation

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mrtnmrls.handykit.feature.light_meter.domain.model.LightReading

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LightMeterScreen(
    modifier: Modifier = Modifier,
    viewModel: LightMeterViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        viewModel.checkLightSensor()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = state.toolDetails?.name.orEmpty())
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        ScreenContent(
            modifier = Modifier.padding(paddingValues),
            state = state
        )
    }


}

@Composable
private fun ScreenContent(modifier: Modifier = Modifier, state: LightMeterState) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (val uiState = state.uiState) {
            is LightMeterUiState.Loading -> {
                LoadingContent()
            }
            is LightMeterUiState.SensorNotAvailable -> {
                ErrorContent("Sensor de luz no disponible")
            }
            is LightMeterUiState.Success -> {
                LightReadingContent(uiState.reading)
            }
            is LightMeterUiState.Error -> {
                ErrorContent(uiState.message)
            }
        }
    }
}

@Composable
private fun LoadingContent() {
    Text(
        text = "Iniciando sensor...",
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
    )
}

@Composable
private fun ErrorContent(message: String) {
    Text(
        text = message,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.error
    )
}

@Composable
private fun LightReadingContent(reading: LightReading) {
    var targetLux by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(reading.lux) {
        targetLux = reading.lux
    }

    val animatedLux by animateFloatAsState(
        targetValue = targetLux,
        animationSpec = tween(durationMillis = 300),
        label = "lux_animation"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "%.0f".format(animatedLux),
            fontSize = 72.sp,
            fontWeight = FontWeight.Light,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "lux",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = getLightDescription(reading.lux),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
        )
    }
}

private fun getLightDescription(lux: Float): String {
    return when {
        lux < 1 -> "Oscuridad total"
        lux < 10 -> "Muy oscuro"
        lux < 50 -> "Oscuro"
        lux < 200 -> "Luz tenue"
        lux < 400 -> "Iluminación interior"
        lux < 1000 -> "Bien iluminado"
        lux < 10000 -> "Luz brillante"
        lux < 25000 -> "Luz del día"
        else -> "Luz solar intensa"
    }
}