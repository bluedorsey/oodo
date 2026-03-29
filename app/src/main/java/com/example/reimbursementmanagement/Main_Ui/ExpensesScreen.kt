package com.example.reimbursementmanagement.Main_Ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AirplanemodeActive
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LocalDining
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reimbursementmanagement.Main_Ui.compo.*
import kotlinx.coroutines.delay

@Composable
fun ExpensesScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToScan: () -> Unit,
    modifier: Modifier = Modifier,
    onItemClick: () -> Unit

) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(150)
        visible = true
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = AppColors.Background,
        bottomBar = {
            CustomBottomNavigationBar(
                currentRoute = "expenses", // Highlight the EXPENSES tab
                onNavigate = { route -> 
                    if (route == "home") onNavigateToHome()
                },
                onScanClick = onNavigateToScan
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            DashboardTopBar() // The same top bar used on HomeScreen

            Spacer(modifier = Modifier.height(24.dp))

            // Header Section
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500)) + slideInVertically(tween(500)) { 50 }
            ) {
                Column(modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding)) {
                    Text(
                        text = "LEDGER ARCHIVE",
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Expense History",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.TextPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Comprehensive record of all reconciled and pending transactions across your corporate accounts.",
                        fontSize = 14.sp,
                        color = AppColors.TextSecondary,
                        lineHeight = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Filter Card Area
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(600, delayMillis = 100)) + slideInVertically(tween(600, delayMillis = 100)) { 100 }
            ) {
                Box(modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding)) {
                    FilterCard()
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // List Component Group 1
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(700, delayMillis = 200)) + slideInVertically(tween(700, delayMillis = 200)) { 100 }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DateSectionHeader("October 24, 2023")

                    HistoryItemCard(
                        icon = Icons.Default.Cloud,
                        title = "Amazon Web Services",
                        category = "Software & Infrastructure",
                        amount = "$1,420.50",
                        transactionId = "ID: #EXP-9921",
                        status = "APPROVED"
                    )

                    HistoryItemCard(
                        icon = Icons.Default.AirplanemodeActive,
                        title = "Delta Air Lines",
                        category = "Corporate Travel",
                        amount = "$842.00",
                        transactionId = "ID: #EXP-9854",
                        status = "PENDING"
                    )
                }
            }

            // List Component Group 2
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(800, delayMillis = 300)) + slideInVertically(tween(800, delayMillis = 300)) { 100 }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    DateSectionHeader("October 22, 2023")

                    HistoryItemCard(
                        icon = Icons.Default.LocalDining,
                        title = "The Blue Door Bistro",
                        category = "Business Dining",
                        amount = "$156.40",
                        transactionId = "ID: #EXP-9712",
                        status = "APPROVED"
                    )

                    HistoryItemCard(
                        icon = Icons.Default.PointOfSale, // Office Depot icon approx
                        title = "Office Depot",
                        category = "General Supplies",
                        amount = "$32.99",
                        transactionId = "ID: #EXP-9650",
                        status = "REJECTED"
                    )
                    
                    HistoryItemCard(
                        icon = Icons.Default.DirectionsCar,
                        title = "Uber Technologies",
                        category = "Local Transport",
                        amount = "$45.20",
                        transactionId = "ID: #EXP-9588",
                        status = "APPROVED"
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))

            // Load Older Records Button
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(900, delayMillis = 400)) + slideInVertically(tween(900, delayMillis = 400)) { 50 }
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = AppDimens.ScreenPadding),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(AppColors.IconSurface)
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Load Older Records",
                            color = AppColors.TextPrimary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = "Load more",
                            tint = AppColors.TextSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
