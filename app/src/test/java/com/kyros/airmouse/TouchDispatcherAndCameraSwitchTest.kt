package com.kyros.airmouse

import com.kyros.airmouse.input.TouchBackend
import com.kyros.airmouse.input.TouchDispatcher
import com.kyros.airmouse.model.ScreenPoint
import org.junit.Assert.assertEquals
import org.junit.Test

class TouchDispatcherAndCameraSwitchTest {
    @Test
    fun dispatchesTapAndDragToBackend() {
        var taps = 0
        var swipes = 0
        val fakeBackend = object : TouchBackend {
            override fun tap(x: Float, y: Float) { taps++ }
            override fun swipe(startX: Float, startY: Float, endX: Float, endY: Float, durationMs: Long) { swipes++ }
        }
        val dispatcher = TouchDispatcher(fakeBackend)
        dispatcher.dispatchTap(ScreenPoint(100f, 200f))
        dispatcher.startDrag(ScreenPoint(100f, 200f))
        dispatcher.finishDrag(ScreenPoint(300f, 400f))
        assertEquals(1, taps)
        assertEquals(1, swipes)
    }
}
