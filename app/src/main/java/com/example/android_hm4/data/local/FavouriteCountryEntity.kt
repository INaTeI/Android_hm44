package com.example.android_hm4.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

import com.example.android_hm4.domain.model.Country


@Entity(tableName = "favourites")
data class FavouriteCountryEntity(
    @PrimaryKey val code: String,
    val name: String,
    val capital: String,
    val region: String,
    val population: Long,
    val flag: String
) {
    fun toCountry() = Country(code, name, capital, region, population, flag)
    companion object {
        fun fromCountry(country: Country) =
            FavouriteCountryEntity(country.code, country.name, country.capital, country.region, country.population, country.flag)
    }
}