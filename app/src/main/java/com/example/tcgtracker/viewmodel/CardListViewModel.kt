package com.example.tcgtracker.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CardListViewModel : ViewModel() {

    private val _cards = MutableLiveData<List<String>>()
    val cards: LiveData<List<String>> = _cards

    fun loadCards() {
        _cards.value = listOf("Pikachu", "Charizard", "Eevee")
    }
}
