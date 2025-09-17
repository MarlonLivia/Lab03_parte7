package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*

@Composable
fun DemoCheckbox() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text(if (checked) "Activado" else "Desactivado")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckbox() { DemoCheckbox() }
