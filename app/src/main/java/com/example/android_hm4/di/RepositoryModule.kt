package com.example.android_hm4.di

import com.example.android_hm4.data.repository.CountryRepositoryImpl
import com.example.android_hm4.domain.repository.CountryRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindCountryRepository(
        impl: CountryRepositoryImpl
    ): CountryRepository
}