package com.kyros.airmouse.model

enum class CameraLensMode { FRONT, BACK }

enum class GestureState {
    IDLE,
    HOVER,
    PINCH_DOWN,
    DRAGGING,
    SCROLL_MODE
}

data class NormalizedPoint(val x: Float, val y: Float)

data class ScreenPoint(val x: Float, val y: Float)

data class CalibrationBounds(
    val minX: Float = 0.15f,
    val maxX: Float = 0.85f,
    val minY: Float = 0.15f,
    val maxY: Float = 0.85f,
    val mirrorX: Boolean = true
)

data class HandFrame(
    val indexTip: NormalizedPoint,
    val thumbTip: NormalizedPoint,
    val middleTip: NormalizedPoint,
    val timestampMs: Long,
    val confidence: Float = 1.0f
)

sealed class GestureEvent {
    data class Move(val point: NormalizedPoint) : GestureEvent()
    data class Tap(val point: NormalizedPoint) : GestureEvent()
    data class DragStart(val point: NormalizedPoint) : GestureEvent()
    data class DragMove(val point: NormalizedPoint) : GestureEvent()
    data class DragEnd(val point: NormalizedPoint) : GestureEvent()
    data class Scroll(val deltaY: Float) : GestureEvent()
}

data class DiagnosticsSnapshot(
    val fps: Float = 0f,
    val latencyMs: Long = 0L,
    val gestureState: GestureState = GestureState.IDLE,
    val cursorX: Float = 0f,
    val cursorY: Float = 0f,
    val activeCamera: CameraLensMode = CameraLensMode.FRONT
)
