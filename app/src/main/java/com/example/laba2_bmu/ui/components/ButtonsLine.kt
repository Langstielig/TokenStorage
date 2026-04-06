package com.example.laba2_bmu.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NotSafeButtonsLine(onSaveClick: () -> Unit, onReadClick: () -> Unit) {
    Row {
        TokenButton("Сохранить", onClick = onSaveClick)
        Spacer(modifier = Modifier.width(16.dp))
        TokenButton("Прочитать изначальный токен", onClick = onReadClick)
    }
}

@Composable
fun SafeButtonsLine(onSaveClick: () -> Unit, onReadClick: () -> Unit, onEncryptedReadClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row {
            TokenButton("Сохранить", onClick = onSaveClick)
            Spacer(modifier = Modifier.width(16.dp))
            TokenButton("Прочитать изначальный токен", onClick = onReadClick)
        }
    }
    TokenButton("Прочитать зашифрованный токен", onEncryptedReadClick)
}