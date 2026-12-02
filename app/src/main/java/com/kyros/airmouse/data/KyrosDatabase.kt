package com.kyros.airmouse.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [CalibrationProfileEntity::class], version = 1, exportSchema = false)
abstract class KyrosDatabase : RoomDatabase() {
    abstract fun calibrationDao(): CalibrationDao

    companion object {
        @Volatile
        private var INSTANCE: KyrosDatabase? = null

        fun getInstance(context: Context): KyrosDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    KyrosDatabase::class.java,
                    "kyros_airmouse.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
