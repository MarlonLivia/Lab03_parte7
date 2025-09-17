package com.example.parte7.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun DemoConstraintLayout() {
    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
        val (txt1, txt2) = createRefs()
        Text(
            "Arriba",
            modifier = Modifier.constrainAs(txt1) {
                top.linkTo(parent.top, margin = 16.dp)
                start.linkTo(parent.start)
            }
        )
        Text(
            "Abajo",
            modifier = Modifier.constrainAs(txt2) {
                bottom.linkTo(parent.bottom, margin = 16.dp)
                end.linkTo(parent.end)
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewConstraintLayout() { DemoConstraintLayout() }
