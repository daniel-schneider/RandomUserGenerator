package com.example.randomusergenerator.data.model.dto

import com.example.randomusergenerator.data.model.User
import com.squareup.moshi.Json

data class RandomUserResponse(
    @Json(name = "results") val results: List<UserDto>,
    @Json(name = "info") val info: InfoDto
)

data class InfoDto(
    @Json(name = "seed") val seed: String?,
    @Json(name = "results") val results: Int?,
    @Json(name = "page") val page: Int?,
    @Json(name = "version") val version: String?
)

data class UserDto(
    @Json(name = "name") val name: NameDto,
    @Json(name = "email") val email: String,
    @Json(name = "phone") val phone: String,
    @Json(name = "picture") val picture: PictureDto,
    @Json(name = "location") val location: LocationDto
)

fun UserDto.toDomain(): User {
    return User(
        fullName = "${name.first} ${name.last}",
        email = email,
        phone = phone,
        city = location.city,
        country = location.country,
        pictureUrl = picture.large
    )
}

data class NameDto(
    @Json(name = "title") val title: String,
    @Json(name = "first") val first: String,
    @Json(name = "last") val last: String
)

data class PictureDto(
    @Json(name = "large") val large: String,
    @Json(name = "medium") val medium: String,
    @Json(name = "thumbnail") val thumbnail: String
)

data class LocationDto(
    @Json(name = "city") val city: String,
    @Json(name = "state") val state: String,
    @Json(name = "country") val country: String
)
