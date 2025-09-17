package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoChip() {
    AssistChip(onClick = {}, label = { Text("Chip ejemplo") })
}

@Preview(showBackground = true)
@Composable
fun PreviewChip() { DemoChip() }
