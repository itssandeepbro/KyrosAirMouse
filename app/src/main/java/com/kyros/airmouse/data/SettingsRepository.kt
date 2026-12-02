package com.kyros.airmouse.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.kyros.airmouse.model.CameraLensMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "kyros_settings")

data class UserSettings(
    val smoothingAlpha: Float = 0.35f,
    val pinchThreshold: Float = 0.055f,
    val mirrorX: Boolean = true,
    val cameraLens: CameraLensMode = CameraLensMode.FRONT
)

class SettingsRepository(private val context: Context) {
    private object Keys {
        val SMOOTHING = floatPreferencesKey("smoothing_alpha")
        val PINCH = floatPreferencesKey("pinch_threshold")
        val MIRROR_X = booleanPreferencesKey("mirror_x")
        val CAMERA_LENS = stringPreferencesKey("camera_lens")
    }

    val settingsFlow: Flow<UserSettings> = context.dataStore.data.map { prefs ->
        UserSettings(
            smoothingAlpha = prefs[Keys.SMOOTHING] ?: 0.35f,
            pinchThreshold = prefs[Keys.PINCH] ?: 0.055f,
            mirrorX = prefs[Keys.MIRROR_X] ?: true,
            cameraLens = runCatching {
                CameraLensMode.valueOf(prefs[Keys.CAMERA_LENS] ?: CameraLensMode.FRONT.name)
            }.getOrDefault(CameraLensMode.FRONT)
        )
    }

    suspend fun updateSmoothing(alpha: Float) {
        context.dataStore.edit { it[Keys.SMOOTHING] = alpha.coerceIn(0.05f, 0.95f) }
    }

    suspend fun updatePinchThreshold(threshold: Float) {
        context.dataStore.edit { it[Keys.PINCH] = threshold.coerceIn(0.02f, 0.15f) }
    }

    suspend fun updateCameraLens(lens: CameraLensMode) {
        context.dataStore.edit { it[Keys.CAMERA_LENS] = lens.name }
    }
}
