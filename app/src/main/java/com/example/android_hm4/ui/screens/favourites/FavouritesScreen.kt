package com.example.android_hm4.ui.screens.favourites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier


import com.example.android_hm4.ui.components.CountryCard
import com.example.android_hm4.viewmodel.CountryViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavouritesScreen(
    vm: CountryViewModel,
    onCountryClick: (String) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Избранное") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    if (vm.favourites.isNotEmpty()) {
                        IconButton(
                            onClick = { vm.clearFavourites() },
                            modifier = Modifier
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Удалить все избранные"
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->

        if (vm.favourites.isEmpty()) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Нет избранных стран")
            }
        } else {
            LazyColumn(
                Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                items(vm.favourites) { country ->
                    CountryCard(
                        country = country,
                        isFavourite = true,
                        onClick = { onCountryClick(country.code) },
                        onFavourite = { vm.toggleFavourite(country) }
                    )
                }
            }
        }
    }
}