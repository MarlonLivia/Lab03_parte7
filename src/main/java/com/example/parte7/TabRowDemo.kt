package com.example.parte7.components

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DemoTabRow() {
    var selectedTab by remember { mutableStateOf(0) }
    TabRow(selectedTabIndex = selectedTab) {
        Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Tab 1") })
        Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Tab 2") })
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTabRow() { DemoTabRow() }
