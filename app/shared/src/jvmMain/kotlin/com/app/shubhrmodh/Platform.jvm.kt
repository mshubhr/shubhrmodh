package com.app.shubhrmodh

import java.time.LocalTime

actual fun prefersReducedMotion(): Boolean = false

actual fun getCurrentTimeString(): String {
    val now = LocalTime.now()
    return "${now.hour}:${if (now.minute < 10) "0${now.minute}" else "${now.minute}"}"
}

