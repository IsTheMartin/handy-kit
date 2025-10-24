package com.mrtnmrls.handykit.feature.bubble_level.presentation.screen

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mrtnmrls.handykit.feature.bubble_level.presentation.event.BubbleLevelEvent
import com.mrtnmrls.handykit.feature.bubble_level.presentation.viewmodel.BubbleLevelViewModel
import kotlin.math.abs

@Composable
fun BubbleLevelScreen(
    onNavigateBack: () -> Unit,
    viewModel: BubbleLevelViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onEvent(BubbleLevelEvent.StartMeasurement)
    }

    val animatedPitch by animateFloatAsState(
        targetValue = uiState.levelData?.pitch ?: 0f,
        label = "pitch"
    )
    val animatedRoll by animateFloatAsState(
        targetValue = uiState.levelData?.roll ?: 0f,
        label = "roll"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título
        Text(
            text = "Nivelador",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 32.dp, bottom = 16.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Indicador visual principal
        CenterBubbleLevel(
            pitch = animatedPitch,
            roll = animatedRoll,
            isLevel = uiState.levelData?.isLevel ?: false
        )

        /*LeftBubbleLevel(
            pitch = animatedPitch,
            roll = animatedRoll
        )*/

        Spacer(modifier = Modifier.height(48.dp))

        // Indicadores numéricos
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            AngleIndicator(
                label = "Roll",
                angle = uiState.levelData?.roll ?: 0f,
                icon = "↕"
            )
            AngleIndicator(
                label = "Pitch",
                angle = uiState.levelData?.pitch ?: 0f,
                icon = "↔"
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Estado de nivelación
        StatusCard(isLevel = uiState.levelData?.isLevel ?: false)
    }
}

@Composable
fun CenterBubbleLevel(
    pitch: Float,
    roll: Float,
    isLevel: Boolean
) {
    Box(
        modifier = Modifier
            .size(300.dp)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val centerX = size.width / 2
            val centerY = size.height / 2
            val radius = size.minDimension / 2

            // Círculo exterior
            drawCircle(
                color = Color.Gray,
                radius = radius,
                center = Offset(centerX, centerY),
                style = Stroke(width = 4.dp.toPx())
            )

            // Líneas de referencia
            drawLine(
                color = Color.Gray.copy(alpha = 0.5f),
                start = Offset(centerX, 0f),
                end = Offset(centerX, size.height),
                strokeWidth = 2.dp.toPx()
            )
            drawLine(
                color = Color.Gray.copy(alpha = 0.5f),
                start = Offset(0f, centerY),
                end = Offset(size.width, centerY),
                strokeWidth = 2.dp.toPx()
            )

            // Burbuja (representa la inclinación)
            val bubbleRadius = 20.dp.toPx()
            val maxOffset = radius - bubbleRadius - 10.dp.toPx()

            val offsetX = (pitch / 45f) * maxOffset
            val offsetY = (roll / 45f) * maxOffset

            val bubbleColor = if (isLevel) Color(0xFF4CAF50) else Color(0xFFFF9800)

            drawCircle(
                color = bubbleColor.copy(alpha = 0.3f),
                radius = bubbleRadius + 5.dp.toPx(),
                center = Offset(centerX + offsetX, centerY + offsetY)
            )

            drawCircle(
                color = bubbleColor,
                radius = bubbleRadius,
                center = Offset(centerX + offsetX, centerY + offsetY)
            )
        }
    }
}

@Composable
fun LeftBubbleLevel(
    modifier: Modifier = Modifier,
    pitch: Float,
    roll: Float,
) {
    Box(
        modifier = modifier
            .size(height = 300.dp, width = 100.dp)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val centerX = size.width / 2
            val centerY = size.height / 2

            drawRect(
                color = Color.Gray,
                size = size
            )

            val bubbleRadius = 20.dp.toPx()
            val bubbleColor = Color(0xFF4CAF50)

            drawCircle(
                color = bubbleColor.copy(alpha = 0.3f),
                radius = bubbleRadius + 5.dp.toPx(),
                center = Offset(centerX, centerY + roll)
            )
        }
    }
}

@Composable
fun AngleIndicator(
    label: String,
    angle: Float,
    icon: String
) {
    Card(
        modifier = Modifier
            .width(140.dp)
            .height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = icon,
                fontSize = 24.sp
            )
            Text(
                text = label,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "${String.format("%.1f", abs(angle))}°",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun StatusCard(isLevel: Boolean) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isLevel)
                Color(0xFF4CAF50).copy(alpha = 0.2f)
            else
                Color(0xFFFF9800).copy(alpha = 0.2f)
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (isLevel) "✓ NIVELADO" else "⚠ NO NIVELADO",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = if (isLevel) Color(0xFF2E7D32) else Color(0xFFF57C00)
            )
        }
    }
}
