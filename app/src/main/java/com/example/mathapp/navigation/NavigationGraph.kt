package com.example.mathapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.mathapp.ui.screens.AboutPage
import com.example.mathapp.ui.screens.FrontPage
import com.example.mathapp.ui.screens.MathPage
import com.example.mathapp.ui.screens.Preferences

@Composable
fun NavigationGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.FRONT_PAGE) {
        composable(Screen.FRONT_PAGE) { FrontPage(navController = navController) }
        composable(Screen.MATH_PAGE) { MathPage(navController = navController) }
        composable(Screen.ABOUT_PAGE) { AboutPage(navController = navController) }
        composable(Screen.PREFERENCES) { Preferences(navController = navController) }
    }
}