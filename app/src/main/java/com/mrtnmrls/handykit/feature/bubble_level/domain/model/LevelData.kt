package com.mrtnmrls.handykit.feature.bubble_level.domain.model

data class LevelData(
    val pitch: Float,  // Inclinación frontal/trasera (en grados)
    val roll: Float,   // Inclinación izquierda/derecha (en grados)
    val isLevel: Boolean
)