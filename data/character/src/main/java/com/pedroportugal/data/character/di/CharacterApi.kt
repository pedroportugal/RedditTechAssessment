package com.pedroportugal.data.character.di

import com.pedroportugal.domain.character.entities.GetCharactersResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApi {

    @GET("character")
    suspend fun getCharacters(@Query("page") page: Int): Response<GetCharactersResponse>
}