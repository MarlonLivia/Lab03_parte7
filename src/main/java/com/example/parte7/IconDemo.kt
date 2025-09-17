package com.example.parte7.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoIcon() {
    Icon(Icons.Default.Star, contentDescription = "Icono ejemplo")
}

@Preview(showBackground = true)
@Composable
fun PreviewIcon() { DemoIcon() }
