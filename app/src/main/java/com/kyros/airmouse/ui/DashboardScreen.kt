package com.kyros.airmouse.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.kyros.airmouse.service.AirMouseForegroundService

@Composable
fun DashboardScreen(vm: AirMouseViewModel) {
    val context = LocalContext.current
    val isRunning by vm.isRunning.collectAsState()
    val diagnostics by vm.diagnostics.collectAsState()

    var hasCameraPerm by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { perms ->
        hasCameraPerm = perms[Manifest.permission.CAMERA] == true
        if (hasCameraPerm && !isRunning) {
            vm.toggleRunning()
            ContextCompat.startForegroundService(
                context,
                Intent(context, AirMouseForegroundService::class.java)
            )
        }
    }

    LaunchedEffect(Unit) {
        if (!hasCameraPerm) {
            val req = buildList {
                add(Manifest.permission.CAMERA)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    add(Manifest.permission.POST_NOTIFICATIONS)
                }
            }.toTypedArray()
            permissionLauncher.launch(req)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Kyros AirMouse Dashboard", style = MaterialTheme.typography.headlineSmall)
        Text("Camera Permission: ${if (hasCameraPerm) "GRANTED" else "REQUIRED"}")
        Text("Service Status: ${if (isRunning) "ACTIVE" else "STOPPED"}")
        Text("Active Camera: ${diagnostics.activeCamera.name}")

        Button(onClick = {
            if (!hasCameraPerm) {
                permissionLauncher.launch(arrayOf(Manifest.permission.CAMERA))
            } else if (!isRunning) {
                vm.toggleRunning()
                ContextCompat.startForegroundService(
                    context,
                    Intent(context, AirMouseForegroundService::class.java)
                )
            } else {
                vm.toggleRunning()
                context.stopService(Intent(context, AirMouseForegroundService::class.java))
            }
        }) {
            Text(if (isRunning) "Stop AirMouse" else "Start AirMouse")
        }

        OutlinedButton(onClick = {
            if (!Settings.canDrawOverlays(context)) {
                context.startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:${context.packageName}")
                    )
                )
            }
        }) {
            Text("Grant Overlay Permission")
        }

        OutlinedButton(onClick = {
            context.startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }) {
            Text("Enable Accessibility Touch")
        }

        Button(onClick = { vm.toggleCameraLens() }) {
            Text("Switch Camera Lens")
        }
    }
}
