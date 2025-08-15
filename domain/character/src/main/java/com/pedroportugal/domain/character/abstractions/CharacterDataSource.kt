package com.pedroportugal.domain.character.abstractions

import com.pedroportugal.domain.character.entities.GetCharactersResponse
import retrofit2.Response

interface CharacterDataSource {

    suspend fun getAll(page: Int): Response<GetCharactersResponse>
}
