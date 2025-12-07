package com.example.modularisationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.commonui.common.BackButton
import com.example.modularisationapp.ui.theme.ModularisationAppTheme
import com.example.modularisationapp.ui.viewmodel.CountDownViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel = CountDownViewModel()
        setContent {
            Box(modifier = Modifier
                .fillMaxSize(),
                contentAlignment = Alignment.Center
            ){
                val counter = viewModel.countDown.collectAsState(initial = 10)
                Text(text = counter.value.toString(), fontSize = 20.sp, modifier = Modifier.size(20.dp))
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