package com.example.tcgtracker

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.tcgtracker.ui.theme.TCGTrackerTheme
import com.example.tcgtracker.viewmodel.CardViewModel
import com.example.tcgtracker.viewmodel.UiState
import kotlinx.coroutines.flow.collectLatest

class EditCardActivity : ComponentActivity() {

    private val vm: CardViewModel by viewModels()
    private var cardId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        cardId = intent.getStringExtra("CARD_ID")
        if (cardId == null) {
            finish()
            return
        }

        // Load the card data into the ViewModel
        vm.loadCard(cardId!!)

        setContent {
            TCGTrackerTheme {
                EditCardActivityContent(vm) { finish() }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditCardActivityContent(vm: CardViewModel, onCardUpdated: () -> Unit) {
    val uiState by vm.formUiState.collectAsState()
    val context = LocalContext.current

    // Listen for the result of the update operation
    LaunchedEffect(Unit) {
        vm.mutationState.collectLatest { state ->
            when (state) {
                is UiState.Success -> {
                    Toast.makeText(context, state.data, Toast.LENGTH_SHORT).show()
                    onCardUpdated()
                }
                is UiState.Error -> {
                    Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                }
                is UiState.Loading -> {
                    // Optionally show a loading indicator
                }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(text = "Edit Card") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.name,
                onValueChange = vm::onNameChange,
                label = { Text("Card Name") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.nameError != null,
                supportingText = { uiState.nameError?.let { Text(it) } }
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = uiState.type,
                onValueChange = vm::onTypeChange,
                label = { Text("Card Type") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = uiState.rarity,
                onValueChange = vm::onRarityChange,
                label = { Text("Card Rarity") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = uiState.price,
                onValueChange = vm::onPriceChange,
                label = { Text("Card Price") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.priceError != null,
                supportingText = { uiState.priceError?.let { Text(it) } }
            )
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = uiState.imageUrl,
                onValueChange = vm::onImageUrlChange,
                label = { Text("Image URL") },
                modifier = Modifier.fillMaxWidth(),
                isError = uiState.imageUrlError != null,
                supportingText = { uiState.imageUrlError?.let { Text(it) } }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { vm.updateCard() },
                enabled = uiState.isFormValid,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Update Card")
            }
        }
    }
}
