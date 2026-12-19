package com.app.shubhrmodh.components.motion

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@Composable
actual fun rememberDeviceOrientationAsState(): State<DeviceTilt> {
    val context = LocalContext.current
    val tiltState = remember { mutableStateOf(DeviceTilt(isAvailable = false)) }

    DisposableEffect(context) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
        val rotationSensor = sensorManager?.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)

        if (sensorManager == null || rotationSensor == null) {
            return@DisposableEffect onDispose {}
        }

        val rotationMatrix = FloatArray(9)
        val orientationAngles = FloatArray(3)
        var smoothedPitch = 0f
        var smoothedRoll = 0f
        val alpha = 0.15f // Low-pass filter smoothing coefficient

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event?.sensor?.type == Sensor.TYPE_ROTATION_VECTOR) {
                    SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
                    SensorManager.getOrientation(rotationMatrix, orientationAngles)

                    // orientationAngles[1] = Pitch (-PI/2 to PI/2)
                    // orientationAngles[2] = Roll (-PI to PI)
                    val rawPitch = (orientationAngles[1] / (Math.PI.toFloat() / 2f)).coerceIn(-1f, 1f)
                    val rawRoll = (orientationAngles[2] / (Math.PI.toFloat() / 2f)).coerceIn(-1f, 1f)

                    // Low-pass filter to eliminate micro-hand jitter
                    smoothedPitch += alpha * (rawPitch - smoothedPitch)
                    smoothedRoll += alpha * (rawRoll - smoothedRoll)

                    tiltState.value = DeviceTilt(
                        pitch = smoothedPitch,
                        roll = smoothedRoll,
                        isAvailable = true
                    )
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        sensorManager.registerListener(listener, rotationSensor, SensorManager.SENSOR_DELAY_GAME)

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    return tiltState
}
