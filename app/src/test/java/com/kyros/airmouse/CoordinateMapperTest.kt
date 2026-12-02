package com.kyros.airmouse

import com.kyros.airmouse.mapping.CoordinateMapper
import com.kyros.airmouse.model.CalibrationBounds
import com.kyros.airmouse.model.NormalizedPoint
import org.junit.Assert.assertEquals
import org.junit.Test

class CoordinateMapperTest {
    @Test
    fun mapsCenterPointToScreenCenter() {
        val mapper = CoordinateMapper(
            screenWidth = 1080,
            screenHeight = 2400,
            bounds = CalibrationBounds(0.1f, 0.9f, 0.1f, 0.9f, mirrorX = true),
            smoothingAlpha = 1.0f
        )
        val out = mapper.map(NormalizedPoint(0.5f, 0.5f))
        assertEquals(540f, out.x, 1f)
        assertEquals(1200f, out.y, 1f)
    }
}
