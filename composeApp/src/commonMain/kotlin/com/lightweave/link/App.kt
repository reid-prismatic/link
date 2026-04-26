package com.lightweave.link

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.lightweave.link.navigation.Screen
import com.lightweave.link.ui.AppDetailScreen
import com.lightweave.link.ui.HomeScreen

@Composable
fun App() {
    MaterialTheme {
        var screen: Screen by remember { mutableStateOf(Screen.Home) }

        when (val current = screen) {
            is Screen.Home -> HomeScreen(
                onAppSelected = { packageId -> screen = Screen.AppDetail(packageId) }
            )
            is Screen.AppDetail -> AppDetailScreen(
                packageId = current.packageId,
                onBack = { screen = Screen.Home },
            )
        }
    }
}
