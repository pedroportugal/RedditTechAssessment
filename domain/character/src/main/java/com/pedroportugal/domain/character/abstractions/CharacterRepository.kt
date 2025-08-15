package com.pedroportugal.domain.character.abstractions

import androidx.paging.PagingData
import com.pedroportugal.domain.character.entities.Character
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    fun getAll(): Flow<PagingData<Character>>
}
