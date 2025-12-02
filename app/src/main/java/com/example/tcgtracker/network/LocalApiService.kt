package com.example.tcgtracker.network

import com.example.tcgtracker.model.Card
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

// Define the base URL for your local Spring Boot backend.
// 10.0.2.2 is the special alias for the host machine's localhost in the Android emulator.
private const val BASE_URL = "http://10.0.2.2:8080/"

// Build the Retrofit object
private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()

/**
 * A Retrofit service interface for your local Spring Boot backend.
 */
interface LocalApiService {
    @GET("cards")
    suspend fun getCards(): List<Card>

    @POST("cards")
    suspend fun addCard(@Body card: Card): Card

    @PUT("cards/{id}")
    suspend fun updateCard(@Path("id") id: Int, @Body card: Card): Card

    @DELETE("cards/{id}")
    suspend fun deleteCard(@Path("id") id: Int) // A successful delete often returns no content
}

/**
 * A public object that exposes the lazy-initialized Retrofit service.
 */
object LocalApi {
    val retrofitService: LocalApiService by lazy {
        retrofit.create(LocalApiService::class.java)
    }
}
