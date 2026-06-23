package com.example.posts.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object  ApiClient {
    fun getRetrofitInstance(): Retrofit {
       /* val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }*/
        val retrofit = Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            //.addConverterFactory()
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit
    }
}