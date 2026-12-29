package com.example.posts

class Repository {

    private val api = Retrofit.apiService

    suspend fun getPosts(): List<Posts>{
        return try {
            api.getPosts()
        } catch (e: Exception) {
            emptyList()
        }
    }
}