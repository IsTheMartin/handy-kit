package com.mrtnmrls.handykit.feature.light_meter.data.repository

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.mrtnmrls.handykit.feature.light_meter.domain.model.LightReading
import com.mrtnmrls.handykit.feature.light_meter.domain.repository.LightSensorRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class LightSensorRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
): LightSensorRepository {

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

    override fun observeLightSensor(): Flow<LightReading> = callbackFlow {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    val lux = it.values[0]
                    trySend(LightReading(lux))
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        lightSensor?.let {
            sensorManager.registerListener(
                listener,
                it,
                SensorManager.SENSOR_DELAY_NORMAL
            )
        }

        awaitClose {
            sensorManager.unregisterListener(listener)
        }
    }

    override fun isAvailable(): Boolean = lightSensor != null
}