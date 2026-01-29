package com.example.applyforcreditcard

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Horizontal Card Selector Component
 * Appears when user scrolls to benefits section or clicks "See benefits"
 * Shows as scrollable pills with the selected card highlighted
 */
@Composable
fun HorizontalCardSelector(
    cards: List<CardData>,
    selectedIndex: Int,
    onCardSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(), color = Color.White, shadowElevation = 4.dp
    ) {
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(cards.size) { index ->
                HorizontalCardSelectorItem(
                    card = cards[index],
                    isSelected = index == selectedIndex,
                    onClick = { onCardSelected(index) })
            }
        }
    }
}

/**
 * Individual Card Selector Item
 */
@Composable
fun HorizontalCardSelectorItem(
    card: CardData, isSelected: Boolean, onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(24.dp))
            .background(if (isSelected) Color.Black else Color(0xFFF5F5F5))
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp)
            .animateContentSize(), contentAlignment = Alignment.Center
    ) {
        Text(
            text = card.name,
            color = if (isSelected) Color.White else Color.Black,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

/**
 * Navigation Pills Component
 * Appears at top when scrolled past threshold
 */
@Composable
fun NavigationPills(
    cards: List<CardData>,
    selectedIndex: Int,
    onPillSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        color = Color.White,
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            cards.forEachIndexed { index, card ->
                PillItem(
                    text = card.name,
                    isSelected = index == selectedIndex,
                    onClick = { onPillSelected(index) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/**
 * Individual Pill Item
 */
@Composable
fun PillItem(
    text: String, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) Color.Black else Color.Transparent)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .animateContentSize(), contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Black,
            fontSize = 13.sp,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
            maxLines = 1
        )
    }
}

/**
 * Bottom Carousel Component
 * Mini carousel that syncs with main carousel
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BottomCarousel(
    pagerState: PagerState, cards: List<CardData>, selectedIndex: Int, onCardSelected: (Int) -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(), color = Color.White, shadowElevation = 16.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentPadding = PaddingValues(horizontal = 80.dp),
                pageSpacing = 12.dp
            ) { page ->
                MiniCardItem(
                    card = cards[page],
                    isSelected = page == selectedIndex,
                    onClick = { onCardSelected(page) })
            }
        }
    }
}

/**
 * Mini Card Item for Bottom Carousel
 */
@Composable
fun MiniCardItem(
    card: CardData, isSelected: Boolean, onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.6f)
            .clip(RoundedCornerShape(12.dp))
            .background(
                when (card.cardType) {
                    CardType.VISA_SIGNATURE -> Color(0xFF1E88E5)
                    CardType.WORLD_MASTERCARD -> Color(0xFF424242)
                    CardType.VISA_PLATINUM -> Color(0xFF37474F)
                }
            )
            .clickable(onClick = onClick), contentAlignment = Alignment.Center
    ) {
        if (isSelected) {
            // Add a subtle border or highlight for selected state
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(4.dp)
                    .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
            )
        }

        Column(
            modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = card.name,
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Featured Benefits Section
 */
@Composable
fun FeaturedBenefitsSection(
    benefits: List<Benefit>
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "✨ Featured benefits",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        benefits.forEach { benefit ->
            FeaturedBenefitCard(benefit = benefit)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

/**
 * Featured Benefit Card
 */
@Composable
fun FeaturedBenefitCard(
    benefit: Benefit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon placeholder
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE3F2FD)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = getIconForBenefit(benefit.icon),
                    contentDescription = null,
                    tint = Color(0xFF1E88E5),
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = benefit.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )

                Text(
                    text = benefit.description,
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

/**
 * All Benefits Section
 */
@Composable
fun AllBenefitsSection(
    benefitCategories: BenefitCategories
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
    ) {
        Text(
            text = "All benefits",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Airline benefits
        BenefitCategory(
            icon = Icons.Default.CheckCircle,
            title = "✈️ Airline benefits",
            benefits = benefitCategories.airline
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Accommodation
        BenefitCategory(
            icon = Icons.Default.AccountCircle,
            title = "🏨 Accommodation",
            benefits = benefitCategories.accommodation
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Transportation
        BenefitCategory(
            icon = Icons.Default.Create,
            title = "🚗 Transportation",
            benefits = benefitCategories.transportation
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Merchants
        BenefitCategory(
            icon = Icons.Default.Person,
            title = "🛍️ Merchants",
            benefits = benefitCategories.merchants
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Lifestyle
        BenefitCategory(
            icon = Icons.Default.Star, title = "🎨 Lifestyle", benefits = benefitCategories.lifestyle
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Protection
        BenefitCategory(
            icon = Icons.Default.Menu,
            title = "🛡️ Protection",
            benefits = benefitCategories.protection
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Support
        BenefitCategory(
            icon = Icons.Default.Place, title = "💬 Support", benefits = benefitCategories.support
        )
    }
}

/**
 * Benefit Category Component
 */
@Composable
fun BenefitCategory(
    icon: ImageVector, title: String, benefits: List<BenefitItem>
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 12.dp)
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )
        }

        benefits.forEach { benefit ->
            BenefitListItem(benefit = benefit)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

/**
 * Benefit List Item
 */
@Composable
fun BenefitListItem(
    benefit: BenefitItem
) {
    Row(
        modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (benefit.isEnabled) Icons.Default.CheckCircle else Icons.Default.Delete,
            contentDescription = null,
            tint = if (benefit.isEnabled) Color(0xFF4CAF50) else Color.Gray,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = benefit.title,
            fontSize = 14.sp,
            color = if (benefit.isEnabled) Color.Black else Color.Gray,
            modifier = Modifier.weight(1f)
        )
    }
}

/**
 * Helper function to get icon for benefit type
 */
private fun getIconForBenefit(iconType: String): ImageVector {
    return when (iconType) {
        "booking" -> Icons.Default.Done
        "shopping" -> Icons.Default.Star
        "medical" -> Icons.Default.CheckCircle
        "lounge" -> Icons.Default.AccountCircle
        "insurance" -> Icons.Default.AddCircle
        "concierge" -> Icons.Default.ArrowDropDown
        else -> Icons.Default.Star
    }
}