package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoTopAppBar() {
    TopAppBar(title = { Text("Demo TopAppBar") })
}

@Preview(showBackground = true)
@Composable
fun PreviewTopAppBar() { DemoTopAppBar() }
