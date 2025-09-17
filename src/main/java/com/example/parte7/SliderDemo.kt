package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoSlider() {
    var value by remember { mutableStateOf(0f) }
    Slider(value = value, onValueChange = { value = it })
}

@Preview(showBackground = true)
@Composable
fun PreviewSlider() { DemoSlider() }
