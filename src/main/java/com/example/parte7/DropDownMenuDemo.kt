package com.example.parte7.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoDropDownMenu() {
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Opción 1") }

    Column {
        Button(onClick = { expanded = true }) { Text(selected) }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            DropdownMenuItem(text = { Text("Opción 1") }, onClick = { selected = "Opción 1"; expanded = false })
            DropdownMenuItem(text = { Text("Opción 2") }, onClick = { selected = "Opción 2"; expanded = false })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDropDownMenu() { DemoDropDownMenu() }
