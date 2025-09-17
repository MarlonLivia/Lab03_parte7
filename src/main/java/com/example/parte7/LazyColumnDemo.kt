package com.example.parte7.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DemoLazyColumn() {
    LazyColumn {
        items(5) { index -> Text("Elemento $index", modifier = Modifier.padding(8.dp)) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyColumn() { DemoLazyColumn() }
