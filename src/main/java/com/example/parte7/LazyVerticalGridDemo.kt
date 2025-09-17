package com.example.parte7.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun DemoLazyVerticalGrid() {
    LazyVerticalGrid(columns = GridCells.Fixed(3), modifier = Modifier.padding(8.dp)) {
        items(9) { index -> Text("Item $index", modifier = Modifier.padding(8.dp)) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyVerticalGrid() { DemoLazyVerticalGrid() }
