package com.example.parte7.components


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DemoSurface() {
    Surface(color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(16.dp)) {
        Text("Soy un Surface", modifier = Modifier.padding(8.dp), color = MaterialTheme.colorScheme.onPrimary)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSurface() { DemoSurface() }
