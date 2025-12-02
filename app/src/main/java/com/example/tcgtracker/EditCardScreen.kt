package com.example.tcgtracker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tcgtracker.viewmodel.CardViewModel
import com.example.tcgtracker.viewmodel.UiState
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditCardScreen(
    viewModel: CardViewModel,
    cardId: String,
    onNavigateUp: () -> Unit
) {
    val uiState by viewModel.formUiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Load the card's data when the screen is first displayed
    LaunchedEffect(key1 = cardId, block = {
        viewModel.loadCard(cardId)
    })

    // Clean up the form state when the screen is disposed
    DisposableEffect(Unit) {
        onDispose {
            viewModel.resetFormState()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.mutationState.collectLatest {
            when(it) {
                is UiState.Success -> {
                    snackbarHostState.showSnackbar("Carta actualizada con éxito")
                    onNavigateUp()
                }
                is UiState.Error -> snackbarHostState.showSnackbar("Error: ${it.message}")
                UiState.Loading -> { /* Optionally show a loading indicator */ }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Editar Carta") },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Name Field
            OutlinedTextField(
                value = uiState.name,
                onValueChange = { viewModel.onNameChange(it) },
                label = { Text("Nombre de la Carta") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.nameError != null,
                supportingText = { uiState.nameError?.let { Text(it) } }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Type Field
            OutlinedTextField(
                value = uiState.type,
                onValueChange = { viewModel.onTypeChange(it) },
                label = { Text("Tipo de Carta") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Rarity Field
            OutlinedTextField(
                value = uiState.rarity,
                onValueChange = { viewModel.onRarityChange(it) },
                label = { Text("Rareza de la Carta") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Image URL Field
            OutlinedTextField(
                value = uiState.imageUrl,
                onValueChange = { viewModel.onImageUrlChange(it) },
                label = { Text("URL de la Imagen") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.imageUrlError != null,
                supportingText = { uiState.imageUrlError?.let { Text(it) } }
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Price Field
            OutlinedTextField(
                value = uiState.price,
                onValueChange = { viewModel.onPriceChange(it) },
                label = { Text("Precio") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.priceError != null,
                supportingText = { uiState.priceError?.let { Text(it) } },
                prefix = { Text("$") }
            )

            Spacer(modifier = Modifier.weight(1f))

            // Update Button
            Button(
                onClick = { viewModel.updateCard() },
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState.isFormValid
            ) {
                Text("Actualizar Carta")
            }
        }
    }
}
