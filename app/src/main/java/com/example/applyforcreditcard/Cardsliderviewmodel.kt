package com.example.applyforcreditcard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel implementing MVI pattern for Card Slider
 */
class CardSliderViewModel : ViewModel() {

    // MVI State
    private val _state = MutableStateFlow(CardSliderState(cards = getSampleCards()))
    val state: StateFlow<CardSliderState> = _state.asStateFlow()

    // MVI Effects (one-time events)
    private val _effect = Channel<CardSliderEffect>(Channel.BUFFERED)
    val effect: Flow<CardSliderEffect> = _effect.receiveAsFlow()

    companion object {
        private const val NAVIGATION_PILLS_THRESHOLD = 50f // 50 points past screen edge
        private const val ALL_BENEFITS_SCROLL_POSITION = 800f // Adjust based on your layout
        private const val HORIZONTAL_SELECTOR_THRESHOLD = 700f // Show horizontal selector when near/at benefits section
    }

    /**
     * Handle incoming events from UI
     */
    fun handleEvent(event: CardSliderEvent) {
        when (event) {
            is CardSliderEvent.OnCardSwipe -> onCardSwipe(event.index)
            is CardSliderEvent.OnSeeBenefitsClicked -> onSeeBenefitsClicked()
            is CardSliderEvent.OnScrollOffsetChanged -> onScrollOffsetChanged(event.offset)
            is CardSliderEvent.OnPillSelected -> onPillSelected(event.index)
            is CardSliderEvent.OnApplyCardClicked -> onApplyCardClicked()
        }
    }

    /**
     * Handle main carousel swipe
     * Updates the selected card index
     */
    private fun onCardSwipe(index: Int) {
        viewModelScope.launch {
            // Update state
            _state.update { currentState ->
                currentState.copy(
                    selectedCardIndex = index
                )
            }

            // Trigger haptic feedback
            _effect.send(CardSliderEffect.TriggerHapticFeedback)
        }
    }

    /**
     * Handle "See benefits" button click
     * Scrolls to "All benefits" section and shows horizontal selector
     */
    private fun onSeeBenefitsClicked() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isScrolledToAllBenefits = true,
                    showHorizontalCardSelector = true
                )
            }
            _effect.send(CardSliderEffect.ScrollToPosition(ALL_BENEFITS_SCROLL_POSITION))
        }
    }

    /**
     * Handle scroll offset changes
     * Shows navigation pills when scrolled past threshold
     * Shows horizontal selector when scrolled to benefits section
     */
    private fun onScrollOffsetChanged(offset: Float) {
        _state.update { currentState ->
            currentState.copy(
                scrollOffset = offset,
                showNavigationPills = offset > NAVIGATION_PILLS_THRESHOLD,
                showHorizontalCardSelector = offset > HORIZONTAL_SELECTOR_THRESHOLD
            )
        }
    }

    /**
     * Handle navigation pill selection
     */
    private fun onPillSelected(index: Int) {
        viewModelScope.launch {
            _state.update { currentState ->
                currentState.copy(
                    selectedCardIndex = index
                )
            }

            // Trigger haptic feedback
            _effect.send(CardSliderEffect.TriggerHapticFeedback)
        }
    }

    /**
     * Handle "Apply for this card" button click
     */
    private fun onApplyCardClicked() {
        viewModelScope.launch {
            val currentCard = _state.value.cards.getOrNull(_state.value.selectedCardIndex)
            currentCard?.let {
                _effect.send(CardSliderEffect.NavigateToCardApplication(it.id))
            }
        }
    }

    /**
     * Get current selected card
     */
    fun getCurrentCard(): CardData? {
        return _state.value.cards.getOrNull(_state.value.selectedCardIndex)
    }
}