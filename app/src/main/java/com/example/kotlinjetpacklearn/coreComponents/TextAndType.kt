package com.example.kotlinjetpacklearn.coreComponents

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun simpleText(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = "Hello JetPack Compose",
            color = Color.Blue,
            fontSize = 30.sp,
            overflow = TextOverflow.Ellipsis
        )

    }
}


@Preview(showSystemUi = true)
@Composable
fun TextPreview(){
    simpleText()
}