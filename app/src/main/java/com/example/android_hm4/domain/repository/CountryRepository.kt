package com.example.android_hm4.domain.repository

import com.example.android_hm4.domain.model.Country

interface CountryRepository {
    suspend fun getCountries(): List<Country>
    suspend fun getCountry(code: String): Country
}