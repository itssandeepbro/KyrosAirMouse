package com.kyros.airmouse.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DiagnosticsScreen(vm: AirMouseViewModel) {
    val diag by vm.diagnostics.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Live Diagnostics", style = MaterialTheme.typography.headlineSmall)
        Text("FPS: ${"%.1f".format(diag.fps)}")
        Text("Latency: ${diag.latencyMs} ms")
        Text("Gesture State: ${diag.gestureState.name}")
        Text("Cursor: (${diag.cursorX.toInt()}, ${diag.cursorY.toInt()})")
        Text("Camera: ${diag.activeCamera.name}")
    }
}
