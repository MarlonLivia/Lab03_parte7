package com.example.parte7.components

import com.google.accompanist.flowlayout.FlowColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.padding

@Composable
fun DemoFlowColumn() {
    FlowColumn(modifier = Modifier.padding(16.dp)) {
        repeat(5) { Text("Item $it", modifier = Modifier.padding(8.dp)) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFlowColumn() { DemoFlowColumn() }
