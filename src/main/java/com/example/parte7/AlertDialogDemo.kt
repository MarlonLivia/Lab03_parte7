package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoAlertDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            title = { Text("Título") },
            text = { Text("Este es un AlertDialog") },
            confirmButton = {
                Button(onClick = { open = false }) { Text("OK") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() { DemoAlertDialog() }
