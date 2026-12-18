package com.app.shubhrmodh

import java.util.Calendar

actual fun prefersReducedMotion(): Boolean = false

actual fun getCurrentTimeString(): String {
    val cal = Calendar.getInstance()
    val hour = cal.get(Calendar.HOUR_OF_DAY)
    val minute = cal.get(Calendar.MINUTE)
    return "$hour:${if (minute < 10) "0$minute" else "$minute"}"
}

