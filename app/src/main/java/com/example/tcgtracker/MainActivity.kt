package com.example.tcgtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.navigation.compose.rememberNavController
import com.example.tcgtracker.ui.theme.TCGTrackerTheme
import com.example.tcgtracker.viewmodel.CardViewModel

class MainActivity : ComponentActivity() {

    // Use the Android-specific viewModels delegate to handle the ViewModel lifecycle
    private val cardViewModel: CardViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Set the content to be our AppNavigation composable
        setContent {
            TCGTrackerTheme {
                // Create a NavController to handle screen navigation
                val navController = rememberNavController()

                // Pass the single CardViewModel instance to the navigation host
                AppNavigation(navController = navController, cardViewModel = cardViewModel)
            }
        }
    }
}
