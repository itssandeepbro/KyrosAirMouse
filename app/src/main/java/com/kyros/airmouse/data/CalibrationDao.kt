package com.kyros.airmouse.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CalibrationDao {
    @Query("SELECT * FROM calibration_profiles ORDER BY createdAtMs DESC")
    fun observeAll(): Flow<List<CalibrationProfileEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(profile: CalibrationProfileEntity): Long

    @Query("DELETE FROM calibration_profiles WHERE id = :id")
    suspend fun deleteById(id: Long)
}
