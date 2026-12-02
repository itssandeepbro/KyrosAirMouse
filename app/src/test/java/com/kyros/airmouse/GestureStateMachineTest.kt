package com.kyros.airmouse

import com.kyros.airmouse.gesture.GestureStateMachine
import com.kyros.airmouse.model.GestureEvent
import com.kyros.airmouse.model.HandFrame
import com.kyros.airmouse.model.NormalizedPoint
import org.junit.Assert.assertTrue
import org.junit.Test

class GestureStateMachineTest {
    @Test
    fun quickPinchAndReleaseEmitsTap() {
        val sm = GestureStateMachine(pinchThreshold = 0.06f, dragHoldMs = 250L)
        sm.process(
            HandFrame(
                indexTip = NormalizedPoint(0.5f, 0.5f),
                thumbTip = NormalizedPoint(0.51f, 0.5f),
                middleTip = NormalizedPoint(0.7f, 0.5f),
                timestampMs = 100L
            )
        )
        val events = sm.process(
            HandFrame(
                indexTip = NormalizedPoint(0.5f, 0.5f),
                thumbTip = NormalizedPoint(0.7f, 0.5f),
                middleTip = NormalizedPoint(0.7f, 0.5f),
                timestampMs = 180L
            )
        )
        assertTrue(events.any { it is GestureEvent.Tap })
    }
}
