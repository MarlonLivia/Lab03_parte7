package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoDialog() {
    var show by remember { mutableStateOf(true) }
    if (show) {
        AlertDialog(
            onDismissRequest = { show = false },
            title = { Text("Dialog") },
            text = { Text("Soy un Dialog simple") },
            confirmButton = {
                Button(onClick = { show = false }) { Text("Cerrar") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDialog() { DemoDialog() }
