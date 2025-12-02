package com.example.tcgtracker.network.model

data class PokemonCardResponse(
    val data: List<ApiCard>
)

data class ApiCard(
    val id: String,
    val name: String,
    val types: List<String>?,
    val images: ApiCardImages?,
    val rarity: String?
)

data class ApiCardImages(
    val small: String,
    val large: String
)