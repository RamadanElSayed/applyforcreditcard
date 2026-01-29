package com.example.applyforcreditcard

import android.view.HapticFeedbackConstants
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

/**
 * Main Card Slider Screen
 */
@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CardSliderScreen(
    viewModel: CardSliderViewModel,
    onNavigateToApplication: (String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val view = LocalView.current
    val scope = rememberCoroutineScope()

    // Scroll state for the main content
    val scrollState = rememberScrollState()

    // Pager state for main carousel
    val mainPagerState = rememberPagerState(
        initialPage = state.selectedCardIndex,
        pageCount = { state.cards.size }
    )

    // Handle effects
    LaunchedEffect(Unit) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                is CardSliderEffect.ScrollToPosition -> {
                    scrollState.animateScrollTo(effect.position.toInt())
                }

                is CardSliderEffect.TriggerHapticFeedback -> {
                    view.performHapticFeedback(HapticFeedbackConstants.CONTEXT_CLICK)
                }

                is CardSliderEffect.NavigateToCardApplication -> {
                    onNavigateToApplication(effect.cardId)
                }
            }
        }
    }

    // Sync main pager with state
    LaunchedEffect(state.selectedCardIndex) {
        if (mainPagerState.currentPage != state.selectedCardIndex) {
            mainPagerState.animateScrollToPage(state.selectedCardIndex)
        }
    }

    // Handle main pager page changes
    LaunchedEffect(mainPagerState.currentPage) {
        snapshotFlow { mainPagerState.currentPage }.collectLatest { page ->
            viewModel.handleEvent(CardSliderEvent.OnCardSwipe(page))
        }
    }

    // Track scroll position
    LaunchedEffect(scrollState.value) {
        viewModel.handleEvent(CardSliderEvent.OnScrollOffsetChanged(scrollState.value.toFloat()))
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top App Bar (Fixed at top, outside HorizontalPager)
            TopAppBar(
                title = { Text("Here if you need 👋") },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back */ }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4A148C)
                )
            )

            // Main content wrapped in HorizontalPager for full-screen swiping
            HorizontalPager(
                state = mainPagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                // Content for each card page
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFF5F5F5))
                        .verticalScroll(scrollState)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))

                    // Main Card Display (not carousel, just the current card)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .padding(horizontal = 60.dp)
                    ) {
                        CardItem(
                            card = state.cards[page],
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Card Title and Description
                    state.cards.getOrNull(page)?.let { card ->
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = card.name,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = card.description,
                                fontSize = 14.sp,
                                color = Color.Gray,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // Apply Button
                    Button(
                        onClick = { viewModel.handleEvent(CardSliderEvent.OnApplyCardClicked) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text("Apply for this card", color = Color.White, fontSize = 16.sp)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // See Benefits Button
                    TextButton(
                        onClick = { viewModel.handleEvent(CardSliderEvent.OnSeeBenefitsClicked) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp)
                    ) {
                        Text("See benefits", color = Color.Black, fontSize = 16.sp)
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Page Indicator
                    PageIndicator(
                        pageCount = state.cards.size,
                        currentPage = page,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Featured Benefits Section
                    state.cards.getOrNull(page)?.let { card ->
                        FeaturedBenefitsSection(benefits = card.featuredBenefits)
                    }

                    Spacer(modifier = Modifier.height(48.dp))

                    // All Benefits Section
                    state.cards.getOrNull(page)?.let { card ->
                        AllBenefitsSection(benefitCategories = card.allBenefits)
                    }

                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }

        // Horizontal Card Selector (fixed below TopAppBar, appears when scrolled)
        AnimatedVisibility(
            visible = state.showHorizontalCardSelector,
            enter = slideInVertically(initialOffsetY = { -it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { -it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .zIndex(10f)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp,
                color = Color.White
            ) {
                Column {
                    Spacer(modifier = Modifier.height(64.dp)) // Space for TopAppBar
                    HorizontalCardSelector(
                        cards = state.cards,
                        selectedIndex = state.selectedCardIndex,
                        onCardSelected = { index ->
                            scope.launch {
                                mainPagerState.animateScrollToPage(index)
                            }
                            viewModel.handleEvent(CardSliderEvent.OnPillSelected(index))
                        }
                    )
                }
            }
        }

        // Bottom CTA Button (appears when scrolled)
        AnimatedVisibility(
            visible = state.showNavigationPills,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .zIndex(10f)
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp,
                color = Color.White
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Button(
                        onClick = { viewModel.handleEvent(CardSliderEvent.OnApplyCardClicked) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                        shape = RoundedCornerShape(25.dp)
                    ) {
                        Text("Apply for this card", color = Color.White, fontSize = 16.sp)
                    }
                }
            }
        }
    }
}

/**
 * Individual Card Item
 */
@Composable
fun CardItem(
    card: CardData,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1.6f)
            .clip(RoundedCornerShape(16.dp))
            .background(
                when (card.cardType) {
                    CardType.VISA_SIGNATURE -> Color(0xFF1E88E5)
                    CardType.WORLD_MASTERCARD -> Color(0xFF424242)
                    CardType.VISA_PLATINUM -> Color(0xFF37474F)
                }
            )
    ) {
        // Card content representation
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "BANK",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.7f)
                )
            }

            Column {
                Text(
                    text = "•••• •••• •••• 1234",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "CARDHOLDER",
                        color = Color.White.copy(alpha = 0.7f),
                        fontSize = 12.sp
                    )

                    // Card logo
                    Box(
                        modifier = Modifier
                            .size(40.dp, 24.dp)
                            .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                    )
                }
            }
        }
    }
}

/**
 * Page Indicator
 */
@Composable
fun PageIndicator(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(pageCount) { index ->
            val isSelected = index == currentPage
            Box(
                modifier = Modifier
                    .width(if (isSelected) 24.dp else 8.dp)
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) Color.Black else Color.Gray.copy(alpha = 0.3f))
                    .animateContentSize()
            )
        }
    }
}

private fun lerp(start: Float, stop: Float, fraction: Float): Float {
    return start + fraction * (stop - start)
}