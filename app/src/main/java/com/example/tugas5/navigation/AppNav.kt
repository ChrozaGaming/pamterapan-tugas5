package com.example.tugas5.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.tugas5.ui.screens.DaftarScreen
import com.example.tugas5.ui.screens.DetailScreen
import com.example.tugas5.ui.screens.LoginScreen

@Composable
fun AppNav() {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = Routes.Login.route
    ) {
        composable(Routes.Login.route) {
            LoginScreen(
                onLogin = { username ->
                    nav.navigate(Routes.Detail.create(nim = "-", nama = username))
                },
                onDaftar = { nav.navigate(Routes.Daftar.route) }
            )
        }

        composable(Routes.Daftar.route) {
            DaftarScreen(
                onSimpan = { nim, nama, _email ->
                    nav.navigate(Routes.Detail.create(nim, nama)) {
                        popUpTo(Routes.Login.route) { inclusive = false }
                    }
                },
                onBack = { nav.popBackStack() }
            )
        }

        composable(
            Routes.Detail.route,
            arguments = listOf(
                navArgument("nim") { type = NavType.StringType; defaultValue = "-" },
                navArgument("nama") { type = NavType.StringType; defaultValue = "-" }
            )
        ) { backStackEntry ->
            val nim = backStackEntry.arguments?.getString("nim").orEmpty().ifBlank { "-" }
            val nama = backStackEntry.arguments?.getString("nama").orEmpty().ifBlank { "-" }

            DetailScreen(
                nim = nim,
                nama = nama,
                onDaftar = { nav.navigate(Routes.Daftar.route) },
                onBack = { nav.popBackStack() }
            )
        }
    }
}
