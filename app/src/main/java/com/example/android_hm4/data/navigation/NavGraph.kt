package com.example.android_hm4.data.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.*

import com.example.android_hm4.ui.screens.detail.CountryDetailScreen
import com.example.android_hm4.ui.screens.favourites.FavouritesScreen
import com.example.android_hm4.ui.screens.list.CountryListScreen
import com.example.android_hm4.viewmodel.CountryViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val vm: CountryViewModel = hiltViewModel()

    NavHost(navController, startDestination = "list") {
        composable("list") {
            CountryListScreen(navController, vm)
        }
        composable("detail/{code}") { backStackEntry ->
            val code = backStackEntry.arguments?.getString("code") ?: ""
            CountryDetailScreen(code, vm) { navController.popBackStack() }
        }
        composable("Favourites") {
            FavouritesScreen(vm, onCountryClick = { code ->
                navController.navigate("detail/$code")
            }, onBack = { navController.popBackStack() })
        }
    }
}