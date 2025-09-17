package com.example.parte7.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DemoSpacer() {
    Column {
        Text("holaa")
        Spacer(modifier = Modifier.height(16.dp))
        Text("Adios")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSpacer() { DemoSpacer() }
