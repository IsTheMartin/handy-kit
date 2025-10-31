package com.mrtnmrls.handykit.feature.light_meter.presentation

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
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
import androidx.compose.material3.Surface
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mrtnmrls.handykit.R
import com.mrtnmrls.handykit.core.ui.views.LoadingView
import com.mrtnmrls.handykit.feature.light_meter.domain.model.LightReading

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LightMeterScreen(
    modifier: Modifier = Modifier,
    viewModel: LightMeterViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val toolTitle = stringResource(state.toolDetails?.name ?: R.string.app_name)

    LaunchedEffect(key1 = Unit) {
        viewModel.checkLightSensor()
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(text = toolTitle)
                },
                navigationIcon = {
                    IconButton(
                        onClick = onNavigateBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = stringResource(R.string.navigate_back)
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
    Surface(
        modifier = modifier
            .fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
        when (val uiState = state.uiState) {
            is LightMeterUiState.Loading -> {
                LoadingView()
            }

            is LightMeterUiState.SensorNotAvailable -> {
                ErrorContent(
                    message = stringResource(R.string.tool_light_meter_no_sensor_available)
                )
            }

            is LightMeterUiState.Success -> {
                LightReadingContent(reading = uiState.reading)
            }

            is LightMeterUiState.Error -> {
                ErrorContent(message = uiState.message)
            }
        }
    }
}

@Composable
private fun LoadingContentView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.tool_light_meter_loading_sensor),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
        )
    }
}

@Composable
private fun ErrorContent(
    modifier: Modifier = Modifier,
    message: String
) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Composable
private fun LightReadingContent(
    modifier: Modifier = Modifier,
    reading: LightReading
) {
    var targetLux by remember { mutableFloatStateOf(0f) }
    val textColor = getContentColorForLux(targetLux)

    LaunchedEffect(reading.lux) {
        targetLux = reading.lux
    }

    val animatedLux by animateFloatAsState(
        targetValue = targetLux,
        animationSpec = tween(durationMillis = 300),
        label = "lux_animation"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(getBackgroundColorForLux(animatedLux)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "%.0f".format(animatedLux),
            fontSize = 72.sp,
            fontWeight = FontWeight.Light,
            color = textColor
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "lux",
            style = MaterialTheme.typography.titleMedium,
            color = textColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(getLightDescription(reading.lux)),
            style = MaterialTheme.typography.bodyMedium,
            color = textColor
        )
    }
}

private fun getLightDescription(lux: Float) = when {
    lux < 1 -> R.string.tool_light_meter_total_darkness_description
    lux < 50 -> R.string.tool_light_meter_very_dark_description
    lux < 200 -> R.string.tool_light_meter_dark_description
    lux < 400 -> R.string.tool_light_meter_dim_light_description
    lux < 1000 -> R.string.tool_light_meter_interior_lighting_description
    lux < 3000 -> R.string.tool_light_meter_well_lit_description
    lux < 7000 -> R.string.tool_light_meter_bright_light_description
    lux < 12000 -> R.string.tool_light_meter_daylight_description
    else -> R.string.tool_light_meter_intense_sunlight_description
}

@Composable
private fun getBackgroundColorForLux(lux: Float): Color {
    val black = Color.Black
    val white = Color.White

    return lerp(black, white, (lux / 6000).coerceIn(0f, 1f))
}

@Composable
private fun getContentColorForLux(lux: Float): Color {
    val white = Color.White
    val black = Color.Black

    return when {
        lux <= 6000f -> white
        else -> black
    }
}

@Preview
@Composable
private fun SensorNotAvailableViewPreview() {
    MaterialTheme {
        ScreenContent(
            state = LightMeterState(uiState = LightMeterUiState.SensorNotAvailable)
        )
    }
}

@Preview
@Composable
private fun ErrorViewPreview() {
    MaterialTheme {
        ScreenContent(
            state = LightMeterState(uiState = LightMeterUiState.Error("Error message"))
        )
    }
}

@Preview
@Composable
private fun DarkLightViewPreview() {
    MaterialTheme {
        ScreenContent(
            state = LightMeterState(
                uiState = LightMeterUiState.Success(
                    LightReading(
                        lux = 100f
                    )
                )
            )
        )
    }
}

@Preview
@Composable
private fun DimLightViewPreview() {
    MaterialTheme {
        ScreenContent(
            state = LightMeterState(
                uiState = LightMeterUiState.Success(
                    LightReading(
                        lux = 3000f
                    )
                )
            )
        )
    }
}

@Preview
@Composable
private fun SunLightViewPreview() {
    MaterialTheme {
        ScreenContent(
            state = LightMeterState(
                uiState = LightMeterUiState.Success(
                    LightReading(
                        lux = 9000f
                    )
                )
            )
        )
    }
}