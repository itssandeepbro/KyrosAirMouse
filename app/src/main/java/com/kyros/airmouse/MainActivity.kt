package com.kyros.airmouse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kyros.airmouse.ui.AirMouseViewModel
import com.kyros.airmouse.ui.CalibrationScreen
import com.kyros.airmouse.ui.DashboardScreen
import com.kyros.airmouse.ui.DiagnosticsScreen
import com.kyros.airmouse.ui.GesturesScreen
import com.kyros.airmouse.ui.SettingsScreen
import com.kyros.airmouse.ui.theme.KyrosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KyrosTheme {
                KyrosAppNav()
            }
        }
    }
}

@Composable
fun KyrosAppNav(vm: AirMouseViewModel = viewModel()) {
    val navController = rememberNavController()
    val routes = listOf("dashboard", "calibration", "gestures", "diagnostics", "settings")
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                routes.forEach { route ->
                    NavigationBarItem(
                        selected = currentRoute == route,
                        onClick = {
                            navController.navigate(route) {
                                launchSingleTop = true
                            }
                        },
                        icon = { Text(route.take(3).uppercase()) },
                        label = { Text(route.replaceFirstChar { it.uppercase() }) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("dashboard") { DashboardScreen(vm) }
            composable("calibration") { CalibrationScreen(vm) }
            composable("gestures") { GesturesScreen(vm) }
            composable("diagnostics") { DiagnosticsScreen(vm) }
            composable("settings") { SettingsScreen(vm) }
        }
    }
}
