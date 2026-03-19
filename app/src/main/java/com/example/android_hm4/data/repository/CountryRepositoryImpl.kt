package com.example.android_hm4.data.repository



import com.example.android_hm4.data.api.CountriesApi
import com.example.android_hm4.domain.model.Country
import com.example.android_hm4.domain.repository.CountryRepository
import javax.inject.Inject

class CountryRepositoryImpl @Inject constructor(
    private val api: CountriesApi
): CountryRepository {

    override suspend fun getCountries(): List<Country> {
        return api.getCountries().map {
            Country(
                name = it.name.common,
                code = it.cca2,
                capital = it.capital?.firstOrNull() ?: "Unknown",
                region = it.region ?: "",
                population = it.population ?: 0,
                flag = it.flags.png
            )
        }
    }

    override suspend fun getCountry(code: String): Country {
        val dto = api.getCountry(code).first()

        return Country(
            name = dto.name.common,
            code = dto.cca2,
            capital = dto.capital?.firstOrNull() ?: "",
            region = dto.region ?: "",
            population = dto.population ?: 0,
            flag = dto.flags.png
        )
    }
}