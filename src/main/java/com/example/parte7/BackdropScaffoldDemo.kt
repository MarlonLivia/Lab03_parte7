package com.example.parte7.components

import androidx.compose.material.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoBackdropScaffold() {
    BackdropScaffold(
        appBar = { TopAppBar(title = { Text("Backdrop Scaffold") }) },
        backLayerContent = { Text("Contenido trasero") },
        frontLayerContent = { Text("Contenido delantero") }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewBackdropScaffold() { DemoBackdropScaffold() }
