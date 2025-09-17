package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*

@Composable
fun DemoRadioButton() {
    var selected by remember { mutableStateOf(false) }
    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
        RadioButton(selected = selected, onClick = { selected = !selected })
        Text(if (selected) "Seleccionado" else "No seleccionado")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRadioButton() { DemoRadioButton() }
