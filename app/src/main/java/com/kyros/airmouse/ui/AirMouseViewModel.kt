package com.kyros.airmouse.ui

import androidx.lifecycle.ViewModel
import com.kyros.airmouse.model.CalibrationBounds
import com.kyros.airmouse.model.CameraLensMode
import com.kyros.airmouse.model.DiagnosticsSnapshot
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AirMouseViewModel : ViewModel() {
    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

    private val _bounds = MutableStateFlow(CalibrationBounds())
    val bounds: StateFlow<CalibrationBounds> = _bounds.asStateFlow()

    private val _smoothing = MutableStateFlow(0.35f)
    val smoothing: StateFlow<Float> = _smoothing.asStateFlow()

    private val _pinchThreshold = MutableStateFlow(0.055f)
    val pinchThreshold: StateFlow<Float> = _pinchThreshold.asStateFlow()

    private val _diagnostics = MutableStateFlow(DiagnosticsSnapshot())
    val diagnostics: StateFlow<DiagnosticsSnapshot> = _diagnostics.asStateFlow()

    fun toggleRunning() {
        _isRunning.update { !it }
    }

    fun toggleCameraLens() {
        _diagnostics.update {
            val next = if (it.activeCamera == CameraLensMode.FRONT) CameraLensMode.BACK else CameraLensMode.FRONT
            it.copy(activeCamera = next)
        }
    }

    fun updateBounds(newBounds: CalibrationBounds) {
        _bounds.value = newBounds
    }

    fun updateSmoothing(alpha: Float) {
        _smoothing.value = alpha.coerceIn(0.05f, 0.95f)
    }

    fun updatePinchThreshold(threshold: Float) {
        _pinchThreshold.value = threshold.coerceIn(0.02f, 0.15f)
    }
}
