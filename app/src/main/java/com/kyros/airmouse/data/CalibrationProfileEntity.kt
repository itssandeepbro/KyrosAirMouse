package com.kyros.airmouse.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "calibration_profiles")
data class CalibrationProfileEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val minX: Float,
    val maxX: Float,
    val minY: Float,
    val maxY: Float,
    val mirrorX: Boolean,
    val smoothingAlpha: Float,
    val createdAtMs: Long = System.currentTimeMillis()
)
