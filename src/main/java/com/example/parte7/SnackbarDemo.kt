package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoSnackbar() {
    Snackbar { Text("Este es un Snackbar") }
}

@Preview(showBackground = true)
@Composable
fun PreviewSnackbar() { DemoSnackbar() }
