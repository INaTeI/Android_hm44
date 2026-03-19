package com.example.android_hm4.data.repository

import com.example.android_hm4.data.local.FavouriteCountryEntity
import com.example.android_hm4.data.local.FavouritesDao
import com.example.android_hm4.domain.model.Country
import javax.inject.Inject

class FavouritesRepository @Inject constructor(
    private val dao: FavouritesDao
) {

    suspend fun getFavourites(): List<Country> {
        return dao.getAll().map { it.toCountry() }
    }

    suspend fun add(country: Country) {
        dao.insert(FavouriteCountryEntity.fromCountry(country))
    }

    suspend fun remove(country: Country) {
        dao.delete(FavouriteCountryEntity.fromCountry(country))
    }

    suspend fun removeAll() {
        dao.deleteAll()
    }
}