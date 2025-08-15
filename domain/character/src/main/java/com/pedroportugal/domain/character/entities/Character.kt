package com.pedroportugal.domain.character.entities

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass
import java.io.Serializable

@JsonClass(generateAdapter = true)
data class Character(

    @Json(name = "id")
    val id: Long,

    @Json(name = "name")
    val name: String,

    @Json(name = "status")
    val status: String,

    @Json(name = "species")
    val species: String,

    @Json(name = "type")
    val type: String,

    @Json(name = "gender")
    val gender: String,

    @Json(name = "origin")
    val origin: CharacterOrigin,

    @Json(name = "location")
    val location: CharacterLocation,

    @Json(name = "image")
    val image: String,

    @Json(name = "episode")
    val episodes: List<String>,

): Serializable