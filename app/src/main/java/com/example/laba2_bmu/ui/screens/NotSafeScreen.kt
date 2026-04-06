package com.example.laba2_bmu.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.laba2_bmu.data.TokenStorage
import com.example.laba2_bmu.ui.components.EnterTokenField
import com.example.laba2_bmu.ui.components.NotSafeButtonsLine
import com.example.laba2_bmu.ui.components.TokenText
import com.example.laba2_bmu.ui.components.TokenTitle

@Composable
fun NotSafeScreen() {
    val context = LocalContext.current
    val storage = TokenStorage(context)

    var token by remember { mutableStateOf("") }
    var savedToken by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TokenTitle("Токен сохраняется в SharedPreferences")
            Spacer(modifier = Modifier.height(16.dp))
            TokenText(savedToken)
            Spacer(modifier = Modifier.height(16.dp))
            EnterTokenField(token) {
                token = it
            }
            Spacer(modifier = Modifier.height(16.dp))
            NotSafeButtonsLine(
                onSaveClick = {
                    storage.saveToken(token)
                    Toast.makeText(
                        context,
                        "Токен сохранён в SharedPreferences",
                        Toast.LENGTH_LONG
                    ).show()
                },
                onReadClick = { savedToken = storage.readToken() }
            )
        }
    }
}