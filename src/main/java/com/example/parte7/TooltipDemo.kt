package com.example.parte7.components

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info

@Composable
fun DemoTooltipFallback() {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = !expanded }) {
            Icon(Icons.Default.Info, contentDescription = "Info")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(
                text = { Text("Hola soy un Tooltip (simulado)") },
                onClick = { expanded = false }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTooltipFallback() { DemoTooltipFallback() }
