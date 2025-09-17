package com.example.parte7.components

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.res.painterResource
import com.example.parte7.R

@Composable
fun DemoImage() {
    Image(
        painter = painterResource(id = R.drawable.niko),
        contentDescription = "Imagen ejemplo"
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewImage() { DemoImage() }
