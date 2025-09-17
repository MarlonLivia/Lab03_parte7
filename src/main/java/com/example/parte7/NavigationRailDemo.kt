package com.example.parte7.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoNavigationRail() {
    NavigationRail {
        NavigationRailItem(
            selected = true,
            onClick = {},
            icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
            label = { Text("Inicio") }
        )
        NavigationRailItem(
            selected = false,
            onClick = {},
            icon = { Icon(Icons.Default.Settings, contentDescription = "Config") },
            label = { Text("Config") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNavigationRail() { DemoNavigationRail() }
