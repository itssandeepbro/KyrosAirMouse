package com.kyros.airmouse.gesture

import com.kyros.airmouse.model.GestureEvent
import com.kyros.airmouse.model.GestureState
import com.kyros.airmouse.model.HandFrame
import com.kyros.airmouse.model.NormalizedPoint
import kotlin.math.hypot

class GestureStateMachine(
    private val pinchThreshold: Float = 0.055f,
    private val dragHoldMs: Long = 220L,
    private val scrollThreshold: Float = 0.05f
) {
    var state: GestureState = GestureState.IDLE
        private set

    private var pinchStartTimeMs: Long = 0L
    private var lastScrollY: Float? = null

    fun process(frame: HandFrame): List<GestureEvent> {
        val events = mutableListOf<GestureEvent>()
        val pinchDist = distance(frame.indexTip, frame.thumbTip)
        val twoFingerDist = distance(frame.indexTip, frame.middleTip)
        val isPinched = pinchDist < pinchThreshold
        val isScrollPose = !isPinched && twoFingerDist < scrollThreshold

        when (state) {
            GestureState.IDLE, GestureState.HOVER -> {
                if (isPinched) {
                    state = GestureState.PINCH_DOWN
                    pinchStartTimeMs = frame.timestampMs
                } else if (isScrollPose) {
                    state = GestureState.SCROLL_MODE
                    lastScrollY = frame.indexTip.y
                } else {
                    state = GestureState.HOVER
                    events.add(GestureEvent.Move(frame.indexTip))
                }
            }

            GestureState.PINCH_DOWN -> {
                if (!isPinched) {
                    state = GestureState.HOVER
                    events.add(GestureEvent.Tap(frame.indexTip))
                } else if (frame.timestampMs - pinchStartTimeMs >= dragHoldMs) {
                    state = GestureState.DRAGGING
                    events.add(GestureEvent.DragStart(frame.indexTip))
                }
            }

            GestureState.DRAGGING -> {
                if (!isPinched) {
                    state = GestureState.HOVER
                    events.add(GestureEvent.DragEnd(frame.indexTip))
                } else {
                    events.add(GestureEvent.DragMove(frame.indexTip))
                }
            }

            GestureState.SCROLL_MODE -> {
                if (!isScrollPose) {
                    state = GestureState.HOVER
                    lastScrollY = null
                } else {
                    val prevY = lastScrollY ?: frame.indexTip.y
                    val dy = frame.indexTip.y - prevY
                    lastScrollY = frame.indexTip.y
                    if (kotlin.math.abs(dy) > 0.002f) {
                        events.add(GestureEvent.Scroll(dy))
                    }
                }
            }
        }
        return events
    }

    fun reset() {
        state = GestureState.IDLE
        pinchStartTimeMs = 0L
        lastScrollY = null
    }

    private fun distance(a: NormalizedPoint, b: NormalizedPoint): Float {
        return hypot(a.x - b.x, a.y - b.y)
    }
}
