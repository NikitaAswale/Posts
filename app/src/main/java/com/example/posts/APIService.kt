package com.example.posts

import retrofit2.http.GET

interface APIService {
        @GET("posts")
        suspend fun getPosts (): List<Posts>
}