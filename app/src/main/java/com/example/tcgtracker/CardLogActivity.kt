package com.example.tcgtracker

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tcgtracker.adapter.CardAdapter
import com.example.tcgtracker.databinding.ActivityCardLogBinding
import com.example.tcgtracker.viewmodel.CardViewModel
import com.example.tcgtracker.viewmodel.UiState
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class CardLogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCardLogBinding
    private lateinit var cardViewModel: CardViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCardLogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        cardViewModel = ViewModelProvider(this).get(CardViewModel::class.java)

        val cardAdapter = CardAdapter()
        binding.rvCardLog.layoutManager = LinearLayoutManager(this)
        binding.rvCardLog.adapter = cardAdapter

        lifecycleScope.launch {
            cardViewModel.listState.collectLatest { state ->
                when (state) {
                    is UiState.Success -> {
                        cardAdapter.submitList(state.data)
                    }
                    is UiState.Loading -> {
                        // Optionally show a loading indicator
                    }
                    is UiState.Error -> {
                        // Optionally show an error message
                    }
                }
            }
        }
    }
}
