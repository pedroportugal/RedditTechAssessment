package com.pedroportugal.domain.character.entities

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
class GetCharactersResponse (

    @Json(name = "results")
    val items: List<Character>?,
)