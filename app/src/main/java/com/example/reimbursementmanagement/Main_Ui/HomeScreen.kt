package com.example.reimbursementmanagement.Main_Ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LaptopMac
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reimbursementmanagement.Main_Ui.compo.*
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit,
    onNavigateToScan: () -> Unit,
    modifier: Modifier = Modifier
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
                currentRoute = "home",
                onNavigate = onNavigate,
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
            DashboardTopBar()

            Spacer(modifier = Modifier.height(24.dp))

            // Welcome Section
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(500)) + slideInVertically(tween(500)) { 50 }
            ) {
                Column(modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding)) {
                    Text(
                        text = "Good morning,\nAshutosh",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.TextPrimary,
                        lineHeight = 36.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Here is your expense overview for October.",
                        fontSize = 14.sp,
                        color = AppColors.TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Summary Cards
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(600, delayMillis = 100)) + slideInVertically(tween(600, delayMillis = 100)) { 100 }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    SummaryCard(
                        title = "Total Expenses",
                        targetValue = 4250.00f,
                        isCurrency = true,
                        statusText = "+12% from last month",
                        statusIconType = 1,
                        isLarge = true
                    )

                    SummaryCard(
                        title = "Pending Approvals",
                        targetValue = 3f,
                        isCurrency = false,
                        statusText = "Awaiting manager review",
                        statusIconType = 2
                    )

                    SummaryCard(
                        title = "Approved Amount",
                        targetValue = 1800.00f,
                        isCurrency = true,
                        statusText = "Processed for next payroll",
                        statusIconType = 3
                    )
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Recent Activity Header
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(700, delayMillis = 200)) + slideInVertically(tween(700, delayMillis = 200)) { 100 }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = AppDimens.ScreenPadding),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Recent\nActivity",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.TextPrimary,
                        lineHeight = 24.sp
                    )
                    
                    SecondaryActionButton(
                        text = "Submit Expense",
                        onClick = onNavigateToScan
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Activity List
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(800, delayMillis = 300)) + slideInVertically(tween(800, delayMillis = 300)) { 100 }
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ActivityItem(
                        icon = Icons.Default.DirectionsCar,
                        title = "Uber",
                        date = "OCT 24, 2023",
                        category = "TRAVEL",
                        amount = "$34.50",
                        status = "APPROVED"
                    )
                    
                    ActivityItem(
                        icon = Icons.Default.Cloud,
                        title = "Amazon Web Services",
                        date = "OCT 22, 2023",
                        category = "INFRASTRUCTURE",
                        amount = "$1,240.00",
                        status = "PENDING"
                    )

                    ActivityItem(
                        icon = Icons.Default.LocalCafe,
                        title = "Starbucks",
                        date = "OCT 21, 2023",
                        category = "MEALS",
                        amount = "$12.80",
                        status = "APPROVED"
                    )

                    ActivityItem(
                        icon = Icons.Default.LaptopMac,
                        title = "Apple Store",
                        date = "OCT 19, 2023",
                        category = "HARDWARE",
                        amount = "$2,499.00",
                        status = "PENDING"
                    )
                    
                    Spacer(modifier = Modifier.height(32.dp)) // Bottom padding
                }
            }
        }
    }
}
