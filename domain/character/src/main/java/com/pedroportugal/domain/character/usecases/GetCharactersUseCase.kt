package com.pedroportugal.domain.character.usecases

import com.pedroportugal.domain.character.abstractions.CharacterRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val characterRepository: CharacterRepository,
) {

    operator fun invoke() = characterRepository.getAll()
}
