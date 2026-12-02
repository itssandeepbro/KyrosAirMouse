package com.kyros.airmouse.mapping

import com.kyros.airmouse.model.CalibrationBounds
import com.kyros.airmouse.model.NormalizedPoint
import com.kyros.airmouse.model.ScreenPoint

class CoordinateMapper(
    private val screenWidth: Int,
    private val screenHeight: Int,
    var bounds: CalibrationBounds = CalibrationBounds(),
    var smoothingAlpha: Float = 0.35f
) {
    private var smoothedX: Float? = null
    private var smoothedY: Float? = null

    fun map(point: NormalizedPoint): ScreenPoint {
        val rawX = if (bounds.mirrorX) 1f - point.x else point.x
        val normX = ((rawX - bounds.minX) / (bounds.maxX - bounds.minX).coerceAtLeast(0.01f))
            .coerceIn(0f, 1f)
        val normY = ((point.y - bounds.minY) / (bounds.maxY - bounds.minY).coerceAtLeast(0.01f))
            .coerceIn(0f, 1f)

        val targetX = normX * screenWidth
        val targetY = normY * screenHeight

        val alpha = smoothingAlpha.coerceIn(0.05f, 1f)
        val outX = smoothedX?.let { it + alpha * (targetX - it) } ?: targetX
        val outY = smoothedY?.let { it + alpha * (targetY - it) } ?: targetY

        smoothedX = outX
        smoothedY = outY
        return ScreenPoint(outX, outY)
    }

    fun resetSmoothing() {
        smoothedX = null
        smoothedY = null
    }
}
