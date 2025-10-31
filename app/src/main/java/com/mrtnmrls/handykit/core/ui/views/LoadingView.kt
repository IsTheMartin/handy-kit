package com.mrtnmrls.handykit.core.ui.views

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.InfiniteTransition
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun LoadingView(
    modifier: Modifier = Modifier
) {
    val randomLoader = remember { Random.nextInt(0, 2) }
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(White),
        contentAlignment = Alignment.Center
    ) {
        when(randomLoader) {
            0 -> TriangleLoader()
            else -> SquareLoader()
        }
    }
}

@Composable
private fun TriangleLoader(
    modifier: Modifier = Modifier,
    size: Dp = 120.dp
) {
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by rotationAnimation(infiniteTransition)

    Canvas(modifier = modifier.size(size)) {
        val canvasSize = this.size.minDimension
        val center = Offset(canvasSize / 2, canvasSize / 2)
        val radius = canvasSize / 2f

        rotate(degrees = rotation, pivot = center) {
            val path = Path().apply {
                moveTo(center.x, center.y - radius)
                lineTo(
                    center.x + radius * cos(Math.toRadians(30.0)).toFloat(),
                    center.y + radius * sin(Math.toRadians(30.0)).toFloat()
                )
                lineTo(
                    center.x - radius * cos(Math.toRadians(30.0)).toFloat(),
                    center.y + radius * sin(Math.toRadians(30.0)).toFloat()
                )
                close()
            }
            drawPath(path, Black)
        }
    }
}

@Composable
private fun SquareLoader(
    modifier: Modifier = Modifier,
    size: Dp = 120.dp
) {
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by rotationAnimation(infiniteTransition)

    Canvas(modifier = modifier.size(size)) {
        val canvasSize = this.size.minDimension
        val center = Offset(canvasSize / 2, canvasSize / 2)
        val rectSize = canvasSize / 2

        rotate(rotation, pivot = center) {
            drawRect(
                color = Black,
                topLeft = Offset(
                    center.x - rectSize / 2,
                    center.y - rectSize / 2
                ),
                size = Size(rectSize, rectSize)
            )
        }
    }
}

@Composable
private fun rotationAnimation(infiniteTransition: InfiniteTransition) =
    infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Restart
        )
    )

@Preview
@Composable
private fun LoadingViewPreview(modifier: Modifier = Modifier) {
    MaterialTheme {
        LoadingView(modifier)
    }
}