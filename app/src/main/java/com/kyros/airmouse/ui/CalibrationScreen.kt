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
fun CalibrationScreen(vm: AirMouseViewModel) {
    val bounds by vm.bounds.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Workspace Calibration", style = MaterialTheme.typography.headlineSmall)
        Text("Horizontal Margin: ${"%.2f".format(bounds.minX)} - ${"%.2f".format(bounds.maxX)}")
        Slider(
            value = bounds.minX,
            onValueChange = { vm.updateBounds(bounds.copy(minX = it, maxX = (1f - it).coerceAtLeast(it + 0.1f))) },
            valueRange = 0.05f..0.4f
        )
        Text("Vertical Margin: ${"%.2f".format(bounds.minY)} - ${"%.2f".format(bounds.maxY)}")
        Slider(
            value = bounds.minY,
            onValueChange = { vm.updateBounds(bounds.copy(minY = it, maxY = (1f - it).coerceAtLeast(it + 0.1f))) },
            valueRange = 0.05f..0.4f
        )
    }
}
