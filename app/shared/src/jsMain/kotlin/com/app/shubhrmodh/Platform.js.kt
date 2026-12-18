package com.app.shubhrmodh

actual fun prefersReducedMotion(): Boolean =
    js("window.matchMedia('(prefers-reduced-motion: reduce)').matches") as Boolean

actual fun getCurrentTimeString(): String {
    return js("(() => { var d = new Date(); var h = d.getHours(); var m = d.getMinutes(); return h + ':' + (m < 10 ? '0' : '') + m; })()") as String
}

