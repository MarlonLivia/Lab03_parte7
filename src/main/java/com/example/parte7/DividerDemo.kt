package com.example.parte7.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoDivider() {
    Column {
        Text("Texto arriba")
        Divider()
        Text("Texto abajo")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDivider() { DemoDivider() }
