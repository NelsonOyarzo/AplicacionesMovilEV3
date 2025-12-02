package com.example.tcgtracker.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Card(
    val id: String = "",
    val name: String,
    val type: String,
    val rarity: String,
    val price: Double,
    val imageUrl: String
) : Parcelable
