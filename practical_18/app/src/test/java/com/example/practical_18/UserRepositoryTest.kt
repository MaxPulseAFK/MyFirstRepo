package com.example.practical_18

import org.junit.Test
import org.mockito.Mockito.*
import org.junit.Assert.*

class UserRepositoryTest {

    private val apiService: ApiService = mock(ApiService::class.java)
    private val userRepository = UserRepository(apiService)

    @Test
    fun testGetUserData() {
        // Налаштовуємо мок, щоб він повертав певний результат
        `when`(apiService.fetchUserData("123")).thenReturn("User Data")

        val result = userRepository.getUserData("123")
        assertEquals("User Data", result)

        // Перевіряємо, чи викликано метод у мок-об'єкта
        verify(apiService).fetchUserData("123")
    }
}
