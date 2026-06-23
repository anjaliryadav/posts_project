package com.example.posts.api

import com.example.posts.models.PostsResponseItem
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.GET

interface ApiInterface {
    @GET("posts")
    suspend fun getPost(): Response<ArrayList<PostsResponseItem>>
}