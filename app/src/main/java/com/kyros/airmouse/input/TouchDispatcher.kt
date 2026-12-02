package com.kyros.airmouse.input

import com.kyros.airmouse.model.ScreenPoint

interface TouchBackend {
    fun tap(x: Float, y: Float)
    fun swipe(startX: Float, startY: Float, endX: Float, endY: Float, durationMs: Long)
}

class AccessibilityTouchBackend : TouchBackend {
    override fun tap(x: Float, y: Float) {
        KyrosAccessibilityService.instance?.performTap(x, y)
    }

    override fun swipe(startX: Float, startY: Float, endX: Float, endY: Float, durationMs: Long) {
        KyrosAccessibilityService.instance?.performSwipe(startX, startY, endX, endY, durationMs)
    }
}

class TouchDispatcher(
    private val backend: TouchBackend = AccessibilityTouchBackend()
) {
    private var dragOrigin: ScreenPoint? = null

    fun dispatchTap(point: ScreenPoint) {
        backend.tap(point.x, point.y)
    }

    fun startDrag(point: ScreenPoint) {
        dragOrigin = point
    }

    fun finishDrag(point: ScreenPoint) {
        val start = dragOrigin ?: return
        backend.swipe(start.x, start.y, point.x, point.y, 200L)
        dragOrigin = null
    }

    fun dispatchScroll(anchor: ScreenPoint, deltaY: Float) {
        val dyPx = (deltaY * 1200f).coerceIn(-400f, 400f)
        backend.swipe(anchor.x, anchor.y, anchor.x, (anchor.y - dyPx).coerceAtLeast(10f), 120L)
    }
}
