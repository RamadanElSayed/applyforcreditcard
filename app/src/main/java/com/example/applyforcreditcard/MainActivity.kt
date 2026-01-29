package com.example.applyforcreditcard

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.applyforcreditcard.ui.theme.CardSliderTheme

/**
 * Main Activity for Card Slider
 * Implements MVI pattern with Jetpack Compose
 */
class CardSliderActivity : ComponentActivity() {

    private val viewModel: CardSliderViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CardSliderTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CardSliderScreen(
                        viewModel = viewModel,
                        onNavigateToApplication = { cardId ->
                            handleCardApplication(cardId)
                        }
                    )
                }
            }
        }
    }

    /**
     * Handle card application navigation
     */
    private fun handleCardApplication(cardId: String) {
        // In a real app, this would navigate to the card application flow
        Toast.makeText(
            this,
            "Navigating to application for card: $cardId",
            Toast.LENGTH_SHORT
        ).show()

        // Example: Navigate to application activity
        // val intent = Intent(this, CardApplicationActivity::class.java)
        // intent.putExtra("CARD_ID", cardId)
        // startActivity(intent)
    }
}