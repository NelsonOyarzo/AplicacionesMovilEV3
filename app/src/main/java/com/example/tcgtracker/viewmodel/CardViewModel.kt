package com.example.tcgtracker.viewmodel

import android.app.Application
import android.util.Patterns
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tcgtracker.data.CardDatabase
import com.example.tcgtracker.model.Card
import com.example.tcgtracker.network.PokemonTcgApi
import com.example.tcgtracker.repository.CardRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormUiState(
    val id: String = "",
    val name: String = "",
    val nameError: String? = null,
    val type: String = "Monster",
    val rarity: String = "Common",
    val imageUrl: String = "",
    val imageUrlError: String? = null,
    val price: String = "",
    val priceError: String? = null,
    val isFormValid: Boolean = false
)

class CardViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CardRepository

    private val _listState = MutableStateFlow<UiState<List<Card>>>(UiState.Loading)
    val listState: StateFlow<UiState<List<Card>>> = _listState.asStateFlow()

    private val _formUiState = MutableStateFlow(FormUiState())
    val formUiState: StateFlow<FormUiState> = _formUiState.asStateFlow()

    private val _mutationState = MutableSharedFlow<UiState<String>>()
    val mutationState = _mutationState.asSharedFlow()

    init {
        val cardDao = CardDatabase.getDatabase(application).cardDao()
        val apiService = PokemonTcgApi.retrofitService
        repository = CardRepository(cardDao, apiService)

        repository.allCards
            .onStart { _listState.value = UiState.Loading }
            .onEach { cards ->
                if (cards.isEmpty()) {
                    refreshCardsFromApi()
                } else {
                    _listState.value = UiState.Success(cards)
                }
            }
            .catch { e -> _listState.value = UiState.Error(e.message ?: "An unknown error occurred") }
            .launchIn(viewModelScope)

        viewModelScope.launch {
            formUiState.collect { state ->
                val isNameValid = state.name.isNotBlank()
                val isPriceValid = state.price.toDoubleOrNull() != null
                val isImageUrlValid = state.imageUrl.isBlank() || Patterns.WEB_URL.matcher(state.imageUrl).matches()

                val newIsFormValid = isNameValid && isPriceValid && isImageUrlValid
                val newNameError = if (isNameValid) null else "El nombre no puede estar vacío"
                val newPriceError = if (isPriceValid) null else "El precio debe ser un número válido"
                val newImageUrlError = if (isImageUrlValid) null else "La URL no es válida"
                
                val newState = state.copy(
                    isFormValid = newIsFormValid,
                    nameError = newNameError,
                    priceError = newPriceError,
                    imageUrlError = newImageUrlError
                )

                if (newState != state) {
                    _formUiState.value = newState
                }
            }
        }
    }

    fun refreshCardsFromApi() {
        viewModelScope.launch {
            _listState.value = UiState.Loading
            try {
                repository.refreshCards()
            } catch (e: Exception) {
                _listState.value = UiState.Error(e.message ?: "Error fetching data from API")
            }
        }
    }

    fun onNameChange(name: String) {
        _formUiState.update { it.copy(name = name) }
    }

    fun onTypeChange(type: String) {
        _formUiState.update { it.copy(type = type) }
    }

    fun onRarityChange(rarity: String) {
        _formUiState.update { it.copy(rarity = rarity) }
    }

    fun onImageUrlChange(imageUrl: String) {
        _formUiState.update { it.copy(imageUrl = imageUrl) }
    }

    fun onPriceChange(price: String) {
        _formUiState.update { it.copy(price = price) }
    }

    fun loadCard(cardId: String) {
        viewModelScope.launch {
            repository.getCardById(cardId).onEach { card ->
                card?.let {
                    _formUiState.value = FormUiState(
                        id = it.id,
                        name = it.name,
                        type = it.type,
                        rarity = it.rarity,
                        imageUrl = it.imageUrl ?: "",
                        price = it.price.toString()
                    )
                }
            }.launchIn(this)
        }
    }

    fun resetFormState() {
        _formUiState.value = FormUiState()
    }

    fun addCard() = viewModelScope.launch {
        if (!_formUiState.value.isFormValid) return@launch
        _mutationState.emit(UiState.Loading)
        try {
            val currentState = _formUiState.value
            val newCard = Card(
                id = currentState.id, // ID is now a String
                name = currentState.name,
                type = currentState.type,
                rarity = currentState.rarity,
                price = currentState.price.toDoubleOrNull() ?: 0.0,
                imageUrl = currentState.imageUrl
            )
            repository.insert(newCard)
            _mutationState.emit(UiState.Success("Carta agregada con éxito"))
            resetFormState()
        } catch (e: Exception) {
            _mutationState.emit(UiState.Error(e.message ?: "Error al agregar la carta"))
        }
    }

    fun updateCard() = viewModelScope.launch {
        if (!_formUiState.value.isFormValid) return@launch
        _mutationState.emit(UiState.Loading)
        try {
            val currentState = _formUiState.value
            val updatedCard = Card(
                id = currentState.id,
                name = currentState.name,
                type = currentState.type,
                rarity = currentState.rarity,
                price = currentState.price.toDoubleOrNull() ?: 0.0,
                imageUrl = currentState.imageUrl
            )
            repository.update(updatedCard)
            _mutationState.emit(UiState.Success("Carta actualizada con éxito"))
        } catch (e: Exception) {
            _mutationState.emit(UiState.Error(e.message ?: "Error al actualizar la carta"))
        }
    }

    fun deleteCard(card: Card) = viewModelScope.launch {
        _mutationState.emit(UiState.Loading)
        try {
            repository.delete(card)
            _mutationState.emit(UiState.Success("Carta eliminada con éxito"))
        } catch (e: Exception) {
            _mutationState.emit(UiState.Error(e.message ?: "Error al eliminar la carta"))
        }
    }
}
