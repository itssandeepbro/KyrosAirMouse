package com.kyros.airmouse.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(vm: AirMouseViewModel) {
    val isRunning by vm.isRunning.collectAsState()
    val diagnostics by vm.diagnostics.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Kyros AirMouse Dashboard", style = MaterialTheme.typography.headlineSmall)
        Text("Service Status: ${if (isRunning) "ACTIVE" else "STOPPED"}")
        Text("Active Camera: ${diagnostics.activeCamera.name}")
        Button(onClick = { vm.toggleRunning() }) {
            Text(if (isRunning) "Stop AirMouse" else "Start AirMouse")
        }
        Button(onClick = { vm.toggleCameraLens() }) {
            Text("Switch Camera Lens")
        }
    }
}
