package com.example.tpsynthese.services

import com.example.tpsynthese.models.Pharmacie
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @GET("pharmacie")
    suspend fun getPharmacies() : List<Pharmacie>

    @GET("pharmacie/{id}")
    suspend fun getPharmacieById(@Path("id") id : String) : Pharmacie

    @POST("pharmacie")
    suspend fun addPharmacie(@Body pharmacie: Pharmacie) : Pharmacie

    @DELETE("pharmacie/{id}")
    suspend fun deletePharmacie(@Path("id") id: String): Response<Unit>

}