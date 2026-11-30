package com.example.practical_18

interface ApiService {
    fun fetchUserData(userId: String): String
}

class UserRepository(private val apiService: ApiService) {
    fun getUserData(userId: String): String {
        return apiService.fetchUserData(userId)
    }
}
