package com.example.parte7.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoFloatingActionButton() {
    FloatingActionButton(onClick = {}) {
        Icon(Icons.Default.Add, contentDescription = "Agregar")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFloatingActionButton() { DemoFloatingActionButton() }
