package com.example.reimbursementmanagement.Main_Ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.reimbursementmanagement.Main_Ui.compo.AppColors
import com.example.reimbursementmanagement.Main_Ui.compo.AppDimens

@Composable
fun ExpenseDetailScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = AppColors.Background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            DetailHeaderTopBar(onBackClick)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Column(modifier = Modifier.padding(horizontal = AppDimens.ScreenPadding)) {
                // Status Pill
                Row(
                    modifier = Modifier
                        .background(color = AppColors.PillPendingBg, shape = RoundedCornerShape(16.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Pending Manager Review",
                        color = AppColors.PillPendingText,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Title
                Text(
                    text = "AWS Subscription",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.PrimaryNavy
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Subtitle
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Date",
                        modifier = Modifier.size(12.dp),
                        tint = AppColors.TextSecondary
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "October 12, 2023 • Infrastructure Services",
                        fontSize = 12.sp,
                        color = AppColors.TextSecondary
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Price Right Aligned
                Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$450.00",
                        fontSize = 42.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = AppColors.PrimaryNavy
                    )
                    Text(
                        text = "TOTAL USD",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.TextSecondary,
                        letterSpacing = 1.sp
                    )
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Receipt Preview Board
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(AppColors.TealBoard),
                    contentAlignment = Alignment.Center
                ) {
                    // Realistic pinned paper receipt mock
                    Box(
                        modifier = Modifier
                            .rotate(-5f)
                            .width(180.dp)
                            .height(140.dp)
                            .shadow(16.dp)
                            .background(Color.White)
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.Receipt, contentDescription = "Receipt Mock", modifier = Modifier.size(32.dp), tint = Color.LightGray)
                            Spacer(Modifier.height(8.dp))
                            Text("AWS INVOICE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray, letterSpacing = 1.sp)
                            Spacer(Modifier.height(4.dp))
                            Divider(color = Color.LightGray)
                            Spacer(Modifier.height(4.dp))
                            Text("Total: $450.00", fontSize = 10.sp, color = Color.Gray)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Approver Notes
                Text(
                    text = "Approver Notes",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.TextPrimary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(AppColors.NoteBackground)
                        .padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .background(AppColors.PillPendingBg, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.ChatBubble, contentDescription = "Note", modifier = Modifier.size(16.dp), tint = AppColors.PillPendingText)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "\"Initial verification complete. Expense aligns with the approved Q3 Infrastructure budget. Forwarding to Finance for final audit against the AWS Reserved Instances contract.\"",
                            fontSize = 13.sp,
                            color = AppColors.TextPrimary,
                            lineHeight = 20.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Sarah Jenkins • Head of Infrastructure • 2 hours ago",
                            fontSize = 11.sp,
                            color = AppColors.TextSecondary
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Approval Timeline
                Text(
                    text = "Approval Timeline",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.TextPrimary
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                ApprovalTimeline()
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Action Buttons
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(AppColors.Divider)
                        .clickable {  }
                        .padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Edit", modifier = Modifier.size(16.dp), tint = AppColors.PrimaryNavy)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Edit Expense Details", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.PrimaryNavy)
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .border(1.dp, AppColors.Divider, RoundedCornerShape(8.dp))
                        .clickable {  }
                        .padding(vertical = 16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Download, contentDescription = "Download", modifier = Modifier.size(16.dp), tint = AppColors.TextPrimary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Download Receipt PDF", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.TextPrimary)
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = "LAST SYNCED WITH ERP: OCT 13, 11:20 AM",
                    fontSize = 9.sp,
                    color = AppColors.TextTertiary,
                    letterSpacing = 1.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(64.dp)) // Padding for bottom navbar
            }
        }
    }
}

@Composable
fun DetailHeaderTopBar(onBackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = AppDimens.ScreenPadding, vertical = 24.dp)
            .statusBarsPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(AppColors.Divider)
                    .clickable { onBackClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = "Profile", tint = AppColors.TextTertiary)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Executive Ledger",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AppColors.PrimaryNavy
            )
        }
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Search",
            tint = AppColors.PrimaryNavy
        )
    }
}

@Composable
fun ApprovalTimeline() {
    Column {
        TimelineItem(
            isFirst = true,
            isLast = false,
            isCompleted = true,
            title = "Submitted",
            subtitle = "Oct 12, 2023 • 09:45 AM",
            icon = Icons.Default.Check
        )
        TimelineItem(
            isFirst = false,
            isLast = false,
            isCompleted = false,
            isInProgress = true,
            title = "Manager Review",
            subtitle = "IN PROGRESS\nAssigned to Sarah Jenkins",
            icon = Icons.Default.Circle
        )
        TimelineItem(
            isFirst = false,
            isLast = false,
            isCompleted = false,
            title = "Finance Approval",
            subtitle = "Pending",
            icon = Icons.Default.AccountBalance
        )
        TimelineItem(
            isFirst = false,
            isLast = true,
            isCompleted = false,
            title = "Director Approval",
            subtitle = "Pending",
            icon = Icons.Default.Gavel
        )
    }
}

@Composable
fun TimelineItem(
    isFirst: Boolean,
    isLast: Boolean,
    isCompleted: Boolean,
    isInProgress: Boolean = false,
    title: String,
    subtitle: String,
    icon: ImageVector
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(28.dp)
        ) {
            if (!isFirst) {
                Box(modifier = Modifier.width(2.dp).weight(1f).background(AppColors.Divider))
            } else {
                Spacer(modifier = Modifier.height(24.dp))
            }
            
            val iconBgColor = when {
                isCompleted -> AppColors.PrimaryNavyLight
                isInProgress -> AppColors.PillPendingBg
                else -> AppColors.IconSurface
            }
            
            val iconTintColor = when {
                isCompleted -> Color.White
                isInProgress -> AppColors.PillPendingText
                else -> AppColors.TextTertiary
            }
            
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(iconBgColor, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                if (isInProgress) {
                    Box(modifier = Modifier.size(10.dp).background(iconTintColor, CircleShape))
                } else {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        modifier = Modifier.size(14.dp),
                        tint = iconTintColor
                    )
                }
            }
            
            if (!isLast) {
                Box(modifier = Modifier.width(2.dp).weight(1f).background(AppColors.Divider))
            } else {
                Spacer(modifier = Modifier.weight(1f))
            }
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.padding(bottom = 32.dp, top = if (isFirst) 24.dp else 4.dp)) {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = if (isCompleted || isInProgress) AppColors.TextPrimary else AppColors.TextTertiary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = if (isInProgress) AppColors.SlatePrimary else AppColors.TextTertiary,
                lineHeight = 16.sp,
                fontWeight = if (isInProgress && subtitle.contains("IN PROGRESS")) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}
