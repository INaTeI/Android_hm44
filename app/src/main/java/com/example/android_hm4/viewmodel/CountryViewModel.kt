package com.example.android_hm4.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.compose.runtime.*
import com.example.android_hm4.ui.state.UiState

import com.example.android_hm4.data.repository.CountryRepositoryImpl
import com.example.android_hm4.data.repository.FavouritesRepository
import com.example.android_hm4.domain.model.Country
import com.example.android_hm4.domain.repository.CountryRepository
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay


@HiltViewModel
class CountryViewModel @Inject constructor(
    private val repository: CountryRepository,
    private val favouritesRepository: FavouritesRepository

) : ViewModel() {
    private var searchJob: Job? = null
    private var allCountries: List<Country> = emptyList()

    var countriesState by mutableStateOf<UiState<List<Country>>>(UiState.Loading)
        private set

    var detailState by mutableStateOf<UiState<Country>>(UiState.Loading)
        private set

    val favourites = mutableStateListOf<Country>()


    init {
        viewModelScope.launch {
            favourites.addAll(favouritesRepository.getFavourites())
        }
    }
    fun toggleFavourite(country: Country) {
        viewModelScope.launch {
            if (favourites.any { it.code == country.code }) {
                favourites.removeAll { it.code == country.code }
                favouritesRepository.remove(country)
            } else {
                favourites.add(country)
                favouritesRepository.add(country)
            }
        }
    }

    fun loadCountries(forceRefresh: Boolean = false) {
        viewModelScope.launch {


            if (allCountries.isNotEmpty() && !forceRefresh) {
                countriesState = UiState.Success(allCountries)
                return@launch
            }

            countriesState = UiState.Loading

            try {
                val list = repository.getCountries()

                allCountries = list
                countriesState =
                    if (list.isEmpty()) UiState.Empty
                    else UiState.Success(list)

            } catch (e: Exception) {
                countriesState = UiState.Error("Ошибка загрузки")
            }
        }
    }

    fun search(query: String) {

        searchJob?.cancel()

        searchJob = viewModelScope.launch {

            delay(400)

            if (query.isBlank()) {
                countriesState = UiState.Success(allCountries)
                return@launch
            }

            val filtered = allCountries.filter {
                it.name.startsWith(query, ignoreCase = true)
            }

            countriesState =
                if (filtered.isEmpty()) UiState.Empty
                else UiState.Success(filtered)
        }
    }

    fun loadCountry(code: String) {
        viewModelScope.launch {
            detailState = UiState.Loading
            try {
                val country = repository.getCountry(code)
                detailState = UiState.Success(country)
            } catch (e: Exception) {
                detailState = UiState.Error("Ошибка загрузки")
            }
        }
    }

    fun clearFavourites() {
        viewModelScope.launch {
            favouritesRepository.removeAll()
            favourites.clear()
        }
    }
}