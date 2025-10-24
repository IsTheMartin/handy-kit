package com.mrtnmrls.handykit.feature.bubble_level.data.sensor

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AccelerometerSensorDataSource @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private val _sensorData = MutableStateFlow(floatArrayOf(0f,0f,0f))
    val sensorData: StateFlow<FloatArray> = _sensorData.asStateFlow()

    private var calibrationX = 0f
    private var calibrationY = 0f

    private val sensorListener = object : SensorEventListener {
        override fun onSensorChanged(event: SensorEvent) {
            if (event.sensor.type == Sensor.TYPE_ACCELEROMETER) {
                val values = event.values.clone()
                _sensorData.update { values }
            }
        }

        override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    }

    fun startListening() {
        accelerometer?.let {
            sensorManager.registerListener(
                sensorListener,
                it,
                SensorManager.SENSOR_DELAY_UI
            )
        }
    }

    fun stopListening() {
        sensorManager.unregisterListener(sensorListener)
    }

    fun isAvailable(): Boolean = accelerometer != null

    fun calibrate(currentX: Float, currentY: Float) {
        calibrationX = currentX
        calibrationY = currentY
    }

    fun getCalibratedValues(rawX: Float, rawY: Float): Pair<Float, Float> {
        return Pair(
            rawX - calibrationX,
            rawY - calibrationY
        )
    }
}
