package com.pedroportugal.data.character.di

import com.pedroportugal.core.network.qualifiers.DemoOkHttpClient
import com.pedroportugal.data.character.datasources.CharacterDataSourceImpl
import com.pedroportugal.data.character.repos.CharacterRepositoryImpl
import com.pedroportugal.domain.character.abstractions.CharacterDataSource
import com.pedroportugal.domain.character.abstractions.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.Reusable
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal interface CharacterDataModule {

    @Binds
    fun bindCharacterRepository(impl: CharacterRepositoryImpl): CharacterRepository

    @Binds
    @Singleton
    fun bindCharacterDataSource(impl: CharacterDataSourceImpl): CharacterDataSource

    companion object {
        private const val API_GATEWAY = "https://rickandmortyapi.com/api/"

        @Reusable
        @Provides
        fun provideCharacterApi(@DemoOkHttpClient httpClient: OkHttpClient): CharacterApi =
            Retrofit.Builder()
                .client(httpClient)
                .baseUrl(API_GATEWAY)
                .addConverterFactory(
                    MoshiConverterFactory
                        .create()
                        .asLenient()
                )
                .build()
                .create(CharacterApi::class.java)
    }
}
