package com.app.shubhrmodh

import kotlin.js.ExperimentalWasmJsInterop

@OptIn(ExperimentalWasmJsInterop::class)
actual fun prefersReducedMotion(): Boolean =
    js("window.matchMedia('(prefers-reduced-motion: reduce)').matches")

@OptIn(ExperimentalWasmJsInterop::class)
actual fun getCurrentTimeString(): String =
    js("(() => { var d = new Date(); var h = d.getHours(); var m = d.getMinutes(); return h + ':' + (m < 10 ? '0' : '') + m; })()")


