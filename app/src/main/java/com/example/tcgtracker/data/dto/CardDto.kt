package com.example.tcgtracker.data.dto

import com.example.tcgtracker.model.Card

// Este es el objeto que viaja por la red (DTO)
data class CardDto(
    val id: String, // Usamos String para ser compatibles con UUID o Long como texto
    val name: String,
    val type: String,
    val rarity: String,
    val imageUrl: String
)

// Función de extensión para mapear el DTO de red a tu modelo de dominio/UI
fun CardDto.toDomainModel(): Card {
    return Card(
        id = this.id,
        name = this.name,
        type = this.type,
        rarity = this.rarity,
        price = 0.0, // El precio puede venir de otro servicio o ser calculado
        imageUrl = this.imageUrl
    )
}

// Función para mapear desde tu modelo de dominio a un DTO para enviar a la API (POST/PUT)
fun Card.toDto(): CardDto {
    return CardDto(
        id = this.id,
        name = this.name,
        type = this.type,
        rarity = this.rarity,
        imageUrl = this.imageUrl
    )
}
