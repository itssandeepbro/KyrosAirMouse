package com.kyros.airmouse.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GesturesScreen(vm: AirMouseViewModel) {
    val pinch by vm.pinchThreshold.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Gesture Tuning", style = MaterialTheme.typography.headlineSmall)
        Text("Index + Thumb Pinch: Click / Hold to Drag")
        Text("Index + Middle Together: Vertical Scroll")
        Text("Pinch Threshold: ${"%.3f".format(pinch)}")
        Slider(
            value = pinch,
            onValueChange = { vm.updatePinchThreshold(it) },
            valueRange = 0.02f..0.12f
        )
    }
}
