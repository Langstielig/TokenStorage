package com.example.laba2_bmu.ui.components

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun TokenButton(buttonText: String, onClick: () -> Unit) {
    TextButton(
        onClick = onClick
    ) {
        Text(buttonText)
    }
}