package com.uandcode.playground

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.uandcode.playground.presentation.ItemsScreen
import com.uandcode.playground.ui.theme.HiltAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HiltAppTheme {
                HiltApp()
            }
        }
    }

}

@Composable
fun HiltApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "items"
    ) {
        composable("items") { ItemsScreen() }
    }
}
