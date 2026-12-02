package com.kyros.airmouse

import android.app.Application
import com.kyros.airmouse.data.KyrosDatabase
import com.kyros.airmouse.data.SettingsRepository

class KyrosApplication : Application() {
    lateinit var database: KyrosDatabase
        private set
    lateinit var settingsRepository: SettingsRepository
        private set

    override fun onCreate() {
        super.onCreate()
        database = KyrosDatabase.getInstance(this)
        settingsRepository = SettingsRepository(this)
    }
}
