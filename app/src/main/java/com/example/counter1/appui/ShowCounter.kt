package com.example.counter1.appui


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ShowCounter( count : Int,modifier: Modifier = Modifier) {
    Text(
        text = count.toString(),
        modifier = modifier
    )
}