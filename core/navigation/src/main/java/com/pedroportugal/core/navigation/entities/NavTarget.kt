package com.pedroportugal.core.navigation.entities

import com.pedroportugal.domain.character.entities.Character

sealed interface NavTarget {

    data object Home : NavTarget

    data class CharacterDetails(val item: Character) : NavTarget
}
