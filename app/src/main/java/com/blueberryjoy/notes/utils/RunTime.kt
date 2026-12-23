package com.blueberryjoy.notes.utils

object RunTime {
    private val times = HashMap<Int?, Long?>()

    fun start(key: Int) {
        times[key] = System.nanoTime()
    }

    fun end(key: Int): String {
        val endTime = System.nanoTime()
        val startTime = times[key]
        times[key] = endTime
        if (startTime == null) return "N/A"
        var time = (endTime - startTime)
        if (time < 10000) return time.toString() + "ns"
        time /= 1000
        if (time < 10000) return time.toString() + "μs"
        time /= 1000
        if (time < 10000) return time.toString() + "ms"
        time /= 1000
        return time.toString() + "s"
    }

    fun endAndShow(key: Int) {
        Message.logW(end(key))
    }
}