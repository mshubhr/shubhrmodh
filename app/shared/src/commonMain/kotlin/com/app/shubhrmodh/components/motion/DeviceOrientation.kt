package com.app.shubhrmodh.components.motion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State

data class DeviceTilt(
    val pitch: Float = 0f,
    val roll: Float = 0f,
    val isAvailable: Boolean = false
)

@Composable
expect fun rememberDeviceOrientationAsState(): State<DeviceTilt>
