package com.example.tcgtracker.repository

import com.example.tcgtracker.data.CardDao
import com.example.tcgtracker.data.CardEntity
import com.example.tcgtracker.model.Card
import com.example.tcgtracker.network.PokemonTcgApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CardRepository(
    private val cardDao: CardDao,
    private val apiService: PokemonTcgApiService
) {

    val allCards: Flow<List<Card>> = cardDao.getAll().map { entities ->
        entities.map { it.toDomainModel() }
    }

    suspend fun refreshCards() {
        try {
            val response = apiService.getCards()
            val cardEntities = response.data.map { apiCard ->
                CardEntity(
                    id = apiCard.id,
                    name = apiCard.name,
                    type = apiCard.types?.firstOrNull() ?: "Unknown"
                )
            }
            cardDao.insertAll(cardEntities)
        } catch (e: Exception) {
            // Handle exceptions, maybe log them
        }
    }

    fun getCardById(id: String): Flow<Card?> {
        return cardDao.getCardById(id).map { it?.toDomainModel() }
    }

    suspend fun insert(card: Card) {
        cardDao.insert(card.toEntity())
    }

    suspend fun update(card: Card) {
        cardDao.update(card.toEntity())
    }

    suspend fun delete(card: Card) {
        cardDao.delete(card.toEntity())
    }
}

private fun CardEntity.toDomainModel(): Card {
    return Card(
        id = this.id,
        name = this.name,
        type = this.type,
        rarity = "",
        price = 0.0,
        imageUrl = ""
    )
}

private fun Card.toEntity(): CardEntity {
    return CardEntity(
        id = this.id,
        name = this.name,
        type = this.type
    )
}
