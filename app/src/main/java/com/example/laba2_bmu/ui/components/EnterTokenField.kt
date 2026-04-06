package com.example.laba2_bmu.ui.components

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable

@Composable
fun EnterTokenField(token: String, onTokenChange: (String) -> Unit) {
    TextField(
        value = token,
        onValueChange = onTokenChange,
        placeholder = { Text("Введите токен") }
    )
}