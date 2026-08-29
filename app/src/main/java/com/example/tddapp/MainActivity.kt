package com.example.tddapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.tddapp.presentation.navigation.TddAppNavHost
import com.example.tddapp.ui.theme.TDDAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TDDAppTheme {
                val navController = rememberNavController()
                TddAppNavHost(navController = navController)
            }
        }
    }
}
