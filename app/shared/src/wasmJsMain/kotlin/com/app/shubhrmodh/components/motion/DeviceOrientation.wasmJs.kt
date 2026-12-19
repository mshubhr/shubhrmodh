package com.app.shubhrmodh.components.motion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

@Composable
actual fun rememberDeviceOrientationAsState(): State<DeviceTilt> {
    return remember { mutableStateOf(DeviceTilt(pitch = 0f, roll = 0f, isAvailable = false)) }
}
