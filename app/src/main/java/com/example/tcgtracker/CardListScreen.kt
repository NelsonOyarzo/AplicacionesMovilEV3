package com.example.tcgtracker

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card as MaterialCard
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshContainer
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.tcgtracker.model.Card
import com.example.tcgtracker.viewmodel.CardViewModel
import com.example.tcgtracker.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardListScreen(
    viewModel: CardViewModel,
    onAddCard: () -> Unit,
    onEditCard: (String) -> Unit
) {
    val listState by viewModel.listState.collectAsState()
    val pullToRefreshState = rememberPullToRefreshState()

    LaunchedEffect(pullToRefreshState.isRefreshing) {
        if (pullToRefreshState.isRefreshing) {
            viewModel.refreshCardsFromApi()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("TCG Tracker (Local Backend)") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddCard) {
                Icon(Icons.Default.Add, contentDescription = "Agregar carta")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .nestedScroll(pullToRefreshState.nestedScrollConnection),
            contentAlignment = Alignment.Center
        ) {
            when (val state = listState) {
                is UiState.Loading -> {
                    CircularProgressIndicator()
                }
                is UiState.Success -> {
                    pullToRefreshState.endRefresh()
                    if (state.data.isEmpty()) {
                        Text("No hay cartas. Desliza para refrescar desde tu backend.", textAlign = TextAlign.Center)
                    } else {
                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(state.data, key = { it.id }) { card ->
                                CardListItem(
                                    card = card,
                                    onEditCard = onEditCard,
                                    onDeleteCard = { viewModel.deleteCard(card) } // Pass the delete action
                                )
                            }
                        }
                    }
                }
                is UiState.Error -> {
                    pullToRefreshState.endRefresh()
                    Text("Error: ${state.message}", textAlign = TextAlign.Center)
                }
            }

            PullToRefreshContainer(
                state = pullToRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}

@Composable
fun CardListItem(card: Card, onEditCard: (String) -> Unit, onDeleteCard: () -> Unit) {
    MaterialCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable { onEditCard(card.id) }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = card.name, style = MaterialTheme.typography.titleLarge)
                Text(text = card.type, style = MaterialTheme.typography.bodyMedium)
                Text(text = "Price: $${card.price}", style = MaterialTheme.typography.bodyLarge)
            }
            IconButton(onClick = onDeleteCard) {
                Icon(Icons.Default.Delete, contentDescription = "Eliminar carta", tint = MaterialTheme.colorScheme.error)
            }
        }
    }
}
