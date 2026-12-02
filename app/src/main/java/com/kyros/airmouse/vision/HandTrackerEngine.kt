package com.kyros.airmouse.vision

import android.content.Context
import android.graphics.Bitmap
import com.google.mediapipe.framework.image.BitmapImageBuilder
import com.google.mediapipe.tasks.core.BaseOptions
import com.google.mediapipe.tasks.vision.core.RunningMode
import com.google.mediapipe.tasks.vision.handlandmarker.HandLandmarker
import com.google.mediapipe.tasks.vision.handlandmarker.HandLandmarkerResult
import com.kyros.airmouse.model.HandFrame
import com.kyros.airmouse.model.NormalizedPoint

class HandTrackerEngine(
    context: Context,
    private val onHandFrame: (HandFrame) -> Unit
) {
    private val landmarker: HandLandmarker

    init {
        val baseOptions = BaseOptions.builder()
            .setModelAssetPath("hand_landmarker.task")
            .build()

        val options = HandLandmarker.HandLandmarkerOptions.builder()
            .setBaseOptions(baseOptions)
            .setRunningMode(RunningMode.LIVE_STREAM)
            .setNumHands(1)
            .setMinHandDetectionConfidence(0.5f)
            .setMinTrackingConfidence(0.5f)
            .setResultListener { result, _ -> handleResult(result) }
            .build()

        landmarker = HandLandmarker.createFromOptions(context, options)
    }

    fun processBitmap(bitmap: Bitmap, timestampMs: Long) {
        val mpImage = BitmapImageBuilder(bitmap).build()
        landmarker.detectAsync(mpImage, timestampMs)
    }

    private fun handleResult(result: HandLandmarkerResult) {
        val landmarks = result.landmarks().firstOrNull() ?: return
        if (landmarks.size < 13) return
        val thumbTip = landmarks[4]
        val indexTip = landmarks[8]
        val middleTip = landmarks[12]

        onHandFrame(
            HandFrame(
                indexTip = NormalizedPoint(indexTip.x(), indexTip.y()),
                thumbTip = NormalizedPoint(thumbTip.x(), thumbTip.y()),
                middleTip = NormalizedPoint(middleTip.x(), middleTip.y()),
                timestampMs = result.timestampMs()
            )
        )
    }

    fun close() {
        landmarker.close()
    }
}
