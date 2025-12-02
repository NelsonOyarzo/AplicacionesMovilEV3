package com.example.tcgtracker.network

import com.example.tcgtracker.database.CardEntity

data class ApiCardList(val data: List<CardEntity>)