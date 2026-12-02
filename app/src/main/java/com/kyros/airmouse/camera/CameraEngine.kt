package com.kyros.airmouse.camera

import android.content.Context
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import com.kyros.airmouse.model.CameraLensMode
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class CameraEngine(
    private val context: Context,
    private val onFrame: (ImageProxy) -> Unit
) {
    private val executor: ExecutorService = Executors.newSingleThreadExecutor()
    private var cameraProvider: ProcessCameraProvider? = null
    var currentLens: CameraLensMode = CameraLensMode.FRONT
        private set

    fun start(lifecycleOwner: LifecycleOwner, lens: CameraLensMode = currentLens) {
        currentLens = lens
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            val provider = future.get()
            cameraProvider = provider
            bindAnalysis(provider, lifecycleOwner, lens)
        }, ContextCompat.getMainExecutor(context))
    }

    fun switchCamera(lifecycleOwner: LifecycleOwner): CameraLensMode {
        val next = if (currentLens == CameraLensMode.FRONT) CameraLensMode.BACK else CameraLensMode.FRONT
        start(lifecycleOwner, next)
        return next
    }

    private fun bindAnalysis(
        provider: ProcessCameraProvider,
        lifecycleOwner: LifecycleOwner,
        lens: CameraLensMode
    ) {
        provider.unbindAll()
        val selector = if (lens == CameraLensMode.FRONT) {
            CameraSelector.DEFAULT_FRONT_CAMERA
        } else {
            CameraSelector.DEFAULT_BACK_CAMERA
        }

        val analysis = ImageAnalysis.Builder()
            .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
            .build()
            .also {
                it.setAnalyzer(executor) { imageProxy ->
                    onFrame(imageProxy)
                }
            }

        provider.bindToLifecycle(lifecycleOwner, selector, analysis)
    }

    fun stop() {
        cameraProvider?.unbindAll()
        executor.shutdown()
    }
}
