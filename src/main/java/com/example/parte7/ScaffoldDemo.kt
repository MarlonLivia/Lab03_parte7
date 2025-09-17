package com.example.parte7.components


import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoScaffold() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Scaffold Prueba") }) },
        floatingActionButton = { FloatingActionButton(onClick = {}) { Icon(Icons.Default.Add, "Add") } }
    ) { padding -> Text("Contenido principal", modifier = Modifier.padding(padding)) }
}

@Preview(showBackground = true)
@Composable
fun PreviewScaffold() { DemoScaffold() }
