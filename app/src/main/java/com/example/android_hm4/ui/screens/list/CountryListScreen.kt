package com.example.android_hm4.ui.screens.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController


import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.unit.dp

import com.example.android_hm4.ui.components.CountryCard
import com.example.android_hm4.ui.state.UiState
import com.example.android_hm4.viewmodel.CountryViewModel
import com.google.accompanist.swiperefresh.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryListScreen(
    navController: NavController,
    vm: CountryViewModel
) {
    val state = vm.countriesState
    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        vm.loadCountries()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Страны мира") },
                actions = {
                    IconButton(onClick = { navController.navigate("Favourites") }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favourites")
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            TextField(
                value = query,
                onValueChange = {
                    query = it
                    vm.search(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                placeholder = { Text("Поиск страны") }
            )

            when (state) {


                is UiState.Loading -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }


                is UiState.Success -> {

                    SwipeRefresh(
                        state = rememberSwipeRefreshState(false),
                        onRefresh = { vm.loadCountries(true) }
                    ) {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize()
                        ) {
                            items(state.data) { country ->
                                CountryCard(
                                    country = country,
                                    isFavourite = vm.favourites.any { it.code == country.code },
                                    onClick = { navController.navigate("detail/${country.code}") },
                                    onFavourite = { vm.toggleFavourite(country) }
                                )
                            }
                        }
                    }
                }

                is UiState.Error -> {
                    Column(
                        Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(state.message)
                        Button(onClick = { vm.loadCountries(true) }) {
                            Text("Retry")
                        }
                    }
                }


                UiState.Empty -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Ничего не найдено")
                }
            }
        }
    }
}