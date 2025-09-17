package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier

@Composable
fun DemoCard() {
    Card(modifier = Modifier.padding(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Soy una Tarjeta", style = MaterialTheme.typography.titleMedium)
            Text("Agrupo contenido con sombra y bordes redondeados.")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard() { DemoCard() }
