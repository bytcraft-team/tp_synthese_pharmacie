package com.example.tpsynthese.services

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object RetrofitClient {

    const val URL  = "https://69e0cdbb29c070e6597c1098.mockapi.io/api/v1/"

    val instance : ApiService by lazy{
        Retrofit.Builder()
            .baseUrl(URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}