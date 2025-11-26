package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.screens.ContactListScreen
import com.example.myapplication.screens.DetailScreen
import com.example.myapplication.screens.HomeScreen

@Composable
fun AppNavigation() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "home") {

        // ----- Màn hình HOME -----
        composable("home") {
            HomeScreen(nav)
        }

        // ----- Danh bạ -----
        composable("contacts") {
            ContactListScreen(nav)
        }

        // ----- Chi tiết -----
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            DetailScreen(nav = nav, id = id)
        }

    }
}
