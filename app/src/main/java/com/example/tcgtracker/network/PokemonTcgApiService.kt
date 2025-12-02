package com.example.tcgtracker.network

import com.example.tcgtracker.network.model.PokemonCardResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

private const val BASE_URL = "https://api.pokemontcg.io/v2/"

private val retrofit = Retrofit.Builder()
    .addConverterFactory(GsonConverterFactory.create())
    .baseUrl(BASE_URL)
    .build()

interface PokemonTcgApiService {
    @GET("cards?q=set.id:swsh1")
    suspend fun getCards(): PokemonCardResponse
}

object PokemonTcgApi {
    val retrofitService: PokemonTcgApiService by lazy {
        retrofit.create(PokemonTcgApiService::class.java)
    }
}