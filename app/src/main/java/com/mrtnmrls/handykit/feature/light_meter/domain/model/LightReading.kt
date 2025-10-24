package com.mrtnmrls.handykit.feature.light_meter.domain.model

data class LightReading(
    val lux: Float,
    val timestamp: Long = System.currentTimeMillis()
)
