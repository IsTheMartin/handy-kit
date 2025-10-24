package com.mrtnmrls.handykit.feature.bubble_level.data.repository

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.mrtnmrls.handykit.feature.bubble_level.data.sensor.AccelerometerSensorDataSource
import com.mrtnmrls.handykit.feature.bubble_level.domain.model.LevelData
import com.mrtnmrls.handykit.feature.bubble_level.domain.repository.SensorRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.abs
import kotlin.math.atan2

@Singleton
class SensorRepositoryImpl @Inject constructor(
    private val context: Context
) : SensorRepository {

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private val levelThreshold = 2.0f // Grados de tolerancia para considerar nivelado

    override fun getLevelData(): Flow<LevelData> = callbackFlow {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event?.let {
                    val x = it.values[0]
                    val y = it.values[1]
                    val z = it.values[2]
                    println("MRTN > x: $x, y: $y, z: $z")



                    // Calcular pitch (inclinación frontal/trasera)
                    val pitch = Math.toDegrees(atan2(x.toDouble(), z.toDouble())).toFloat()

                    // Calcular roll (inclinación izquierda/derecha)
                    val roll = Math.toDegrees(atan2(y.toDouble(), z.toDouble())).toFloat()

                    // Determinar si está nivelado
                    val isLevel = abs(pitch) < levelThreshold && abs(roll) < levelThreshold

                    trySend(LevelData(pitch, roll, isLevel))
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        sensorManager.registerListener(
            listener,
            accelerometer,
            SensorManager.SENSOR_DELAY_UI
        )

        awaitClose {
            sensorManager.unregisterListener(listener)
        }
    }

    override fun startListening() {
        // Ya se maneja en el Flow
    }

    override fun stopListening() {
        // Ya se maneja en el Flow cuando se cancela
    }
}