package com.example.tcgtracker.network

import com.example.tcgtracker.database.CardEntity
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {

    @GET("cards")
    suspend fun getCards(): Response<ApiCardList>

    @POST("cards")
    suspend fun createCard(@Body card: CardEntity): Response<CardEntity>

    @DELETE("cards/{id}")
    suspend fun deleteCard(@Path("id") id: Int): Response<Unit>
}