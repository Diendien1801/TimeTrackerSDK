package com.example.timetracker

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class TimeTrackerTest {

    @Before
    fun setup() {

        TimeTracker.logger = { _, msg -> println(msg) }
        TimeTracker.isEnabled = true
        TimeTracker.reset()
    }

    @Test
    fun testStartAndStop_ShouldRecordDuration() {
        TimeTracker.start("task1")
        Thread.sleep(100) // Giả lập task chạy 100ms
        TimeTracker.stop("task1")

        val duration = TimeTracker.getDuration("task1")
        assertNotNull(duration)
        assertTrue("Duration should be >= 100ms", duration!! >= 100)
    }

    @Test
    fun testStopWithoutStart_ShouldLogWarning() {
        TimeTracker.stop("unknown")
        val duration = TimeTracker.getDuration("unknown")
        assertNull(duration)
    }

    @Test
    fun testReset_ShouldClearData() {
        TimeTracker.start("taskA")
        Thread.sleep(10)
        TimeTracker.stop("taskA")

        assertNotNull(TimeTracker.getDuration("taskA"))

        TimeTracker.reset()
        assertNull(TimeTracker.getDuration("taskA"))
    }

    @Test
    fun testMeasureFunction_ShouldAutoStartAndStop() {
        val result = TimeTracker.measure("measureTest") {
            Thread.sleep(50)
            return@measure 42
        }

        val duration = TimeTracker.getDuration("measureTest")
        assertEquals(42, result)
        assertNotNull(duration)
        assertTrue(duration!! >= 50)
    }
}
