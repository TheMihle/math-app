package com.example.mathapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.mathapp.navigation.NavigationGraph
import com.example.mathapp.ui.theme.MathAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MathAppTheme(dynamicColor = false) {
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {Spacer(modifier = Modifier.height(40.dp))},
                    bottomBar = {Spacer(modifier = Modifier.height(20.dp))},) { innerPadding ->
                    MathApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MathApp(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        val navController = rememberNavController()
        NavigationGraph(navController = navController)
    }
}


