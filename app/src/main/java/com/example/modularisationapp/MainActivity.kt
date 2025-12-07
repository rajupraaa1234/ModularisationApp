package com.example.modularisationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.commonui.common.BackButton
import com.example.modularisationapp.ui.theme.ModularisationAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ModularisationAppTheme {
                BackButton()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    BackButton()
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ModularisationAppTheme {
        Greeting("Android")
    }
}