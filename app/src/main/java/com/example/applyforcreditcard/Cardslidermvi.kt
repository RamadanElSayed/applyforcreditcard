package com.example.applyforcreditcard

/**
 * MVI State for Card Slider Screen
 */
data class CardSliderState(
    val cards: List<CardData> = emptyList(),
    val selectedCardIndex: Int = 0,
    val isScrolledToAllBenefits: Boolean = false,
    val showNavigationPills: Boolean = false,
    val showHorizontalCardSelector: Boolean = false, // Shows when scrolled to benefits or after "See benefits" click
    val scrollOffset: Float = 0f
)

/**
 * MVI Events - User actions
 */
sealed class CardSliderEvent {
    data class OnCardSwipe(val index: Int) : CardSliderEvent()
    object OnSeeBenefitsClicked : CardSliderEvent()
    data class OnScrollOffsetChanged(val offset: Float) : CardSliderEvent()
    data class OnPillSelected(val index: Int) : CardSliderEvent()
    object OnApplyCardClicked : CardSliderEvent()
}

/**
 * MVI Effects - One-time events
 */
sealed class CardSliderEffect {
    data class ScrollToPosition(val position: Float) : CardSliderEffect()
    object TriggerHapticFeedback : CardSliderEffect()
    data class NavigateToCardApplication(val cardId: String) : CardSliderEffect()
}

/**
 * Card Data Model
 */
data class CardData(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val cardType: CardType,
    val featuredBenefits: List<Benefit>,
    val allBenefits: BenefitCategories
)

enum class CardType {
    VISA_SIGNATURE,
    WORLD_MASTERCARD,
    VISA_PLATINUM
}

data class Benefit(
    val title: String,
    val description: String,
    val icon: String
)

data class BenefitCategories(
    val airline: List<BenefitItem>,
    val accommodation: List<BenefitItem>,
    val transportation: List<BenefitItem>,
    val merchants: List<BenefitItem>,
    val lifestyle: List<BenefitItem>,
    val protection: List<BenefitItem>,
    val support: List<BenefitItem>
)

data class BenefitItem(
    val title: String,
    val description: String,
    val isEnabled: Boolean
)

/**
 * Sample data for testing
 */
fun getSampleCards(): List<CardData> {
    return listOf(
        CardData(
            id = "visa-signature",
            name = "Visa Signature",
            description = "A sophisticated card for your distinguished lifestyle with unparalleled benefits.",
            imageUrl = "visa_signature",
            cardType = CardType.VISA_SIGNATURE,
            featuredBenefits = listOf(
                Benefit("10% off Booking.com", "Go where anyone else in the world", "booking"),
                Benefit("European Shopping Village offers", "Who doesn't love some retail therapy", "shopping"),
                Benefit("Travel medical insurance", "Travel with peace of mind", "medical")
            ),
            allBenefits = BenefitCategories(
                airline = listOf(
                    BenefitItem("Complimentary airport lounge access", "", true),
                    BenefitItem("Mastercard travel rewards", "", true),
                    BenefitItem("Airport security fast track services", "", true)
                ),
                accommodation = listOf(
                    BenefitItem("Complimentary airport lounge access", "", true),
                    BenefitItem("Mastercard travel rewards", "", true),
                    BenefitItem("Airport security fast track services", "", true)
                ),
                transportation = listOf(
                    BenefitItem("Hertz Gold Plus Rewards President's Circle Membership", "", true),
                    BenefitItem("Avis Car Rental discounts", "", false),
                    BenefitItem("Complimentary airport transfers with children", "", true)
                ),
                merchants = listOf(
                    BenefitItem("European shopping village offers", "", true),
                    BenefitItem("Country discounts", "", true),
                    BenefitItem("Farfetch", "", true)
                ),
                lifestyle = listOf(
                    BenefitItem("Priceless cities", "", false),
                    BenefitItem("Priceless specials", "", false),
                    BenefitItem("Lingokids", "", true)
                ),
                protection = listOf(
                    BenefitItem("Travel inconvenience insurance", "", false),
                    BenefitItem("Travel medical insurance", "", true),
                    BenefitItem("Travel insurance confirmation letter", "", true)
                ),
                support = listOf(
                    BenefitItem("Medical tourism concierge", "", true),
                    BenefitItem("World Elite Mastercard Concierge", "", true),
                    BenefitItem("Mastercard Travel & Lifestyle Concierge", "", false)
                )
            )
        ),
        CardData(
            id = "world-mastercard",
            name = "World Mastercard",
            description = "A sophisticated card for your distinguished lifestyle with unparalleled benefits.",
            imageUrl = "world_mastercard",
            cardType = CardType.WORLD_MASTERCARD,
            featuredBenefits = listOf(
                Benefit("Airport lounge access", "Relax before your flight", "lounge"),
                Benefit("Travel insurance", "Comprehensive coverage", "insurance"),
                Benefit("Concierge service", "24/7 assistance", "concierge")
            ),
            allBenefits = BenefitCategories(
                airline = listOf(
                    BenefitItem("Complimentary airport lounge access", "", true),
                    BenefitItem("Priority boarding", "", true),
                    BenefitItem("Airport security fast track services", "", true)
                ),
                accommodation = listOf(
                    BenefitItem("Hotel upgrades", "", true),
                    BenefitItem("Late checkout", "", true),
                    BenefitItem("Complimentary breakfast", "", true)
                ),
                transportation = listOf(
                    BenefitItem("Car rental discounts", "", true),
                    BenefitItem("Airport transfers", "", true),
                    BenefitItem("Railway lounge access", "", true)
                ),
                merchants = listOf(
                    BenefitItem("Retail discounts", "", true),
                    BenefitItem("Dining offers", "", true),
                    BenefitItem("Entertainment perks", "", true)
                ),
                lifestyle = listOf(
                    BenefitItem("Exclusive events", "", true),
                    BenefitItem("Golf course access", "", true),
                    BenefitItem("Spa treatments", "", true)
                ),
                protection = listOf(
                    BenefitItem("Purchase protection", "", true),
                    BenefitItem("Extended warranty", "", true),
                    BenefitItem("Price protection", "", true)
                ),
                support = listOf(
                    BenefitItem("Concierge service", "", true),
                    BenefitItem("Travel assistance", "", true),
                    BenefitItem("Legal assistance", "", true)
                )
            )
        )
    )
}