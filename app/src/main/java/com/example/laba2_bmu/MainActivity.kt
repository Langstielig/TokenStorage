package com.example.laba2_bmu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.laba2_bmu.navigation.TokenApp
import com.example.laba2_bmu.ui.theme.Laba2_BMUTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TokenApp()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Laba2_BMUTheme {
        TokenApp()
    }
}