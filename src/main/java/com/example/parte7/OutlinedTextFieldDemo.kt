package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(value = text, onValueChange = { text = it }, label = { Text("Nombre") })
}

@Preview(showBackground = true)
@Composable
fun PreviewOutlinedTextField() { DemoOutlinedTextField() }
