package com.example.randomusergenerator.data.model.dto

import com.example.randomusergenerator.data.model.User
import org.junit.Assert.assertEquals
import org.junit.Test

class UserMapperTest {

    @Test
    fun `map UserDto to User correctly`() {
        // Arrange: fake DTO
        val dto = UserDto(
            name = NameDto(title = "Mr", first = "John", last = "Doe"),
            email = "john.doe@example.com",
            phone = "123-456-7890",
            picture = PictureDto(
                large = "https://example.com/large.jpg",
                medium = "https://example.com/medium.jpg",
                thumbnail = "https://example.com/thumb.jpg"
            ),
            location = LocationDto(
                city = "Seattle",
                state = "Washington",
                country = "USA"
            )
        )

        // Act: map to domain
        val user: User = dto.toDomain()

        // Assert: values match expectations
        assertEquals("John Doe", user.fullName)
        assertEquals("john.doe@example.com", user.email)
        assertEquals("123-456-7890", user.phone)
        assertEquals("Seattle", user.city)
        assertEquals("USA", user.country)
        assertEquals("https://example.com/large.jpg", user.pictureUrl)
    }

}