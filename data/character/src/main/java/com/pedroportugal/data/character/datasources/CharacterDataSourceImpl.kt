package com.pedroportugal.data.character.datasources

import com.pedroportugal.data.character.di.CharacterApi
import com.pedroportugal.domain.character.abstractions.CharacterDataSource
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class CharacterDataSourceImpl @Inject constructor(
    private val api: CharacterApi
) : CharacterDataSource {

    override suspend fun getAll(page: Int) = api.getCharacters(page)
}