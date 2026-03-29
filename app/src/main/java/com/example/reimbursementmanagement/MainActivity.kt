package com.example.reimbursementmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.reimbursementmanagement.Main_Ui.HomeScreen
import com.example.reimbursementmanagement.Main_Ui.NewExpenseScreen
import com.example.reimbursementmanagement.ui.theme.ReimbursementManagementTheme

import com.cloudinary.android.MediaManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        enableEdgeToEdge()
        setContent {
            ReimbursementManagementTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ExecutiveLedgerApp()
                }
            }
        }
    }
}

@Composable
fun ExecutiveLedgerApp() {
    var currentScreen by remember { mutableStateOf("Home") }

    Crossfade(
        targetState = currentScreen,
        animationSpec = tween(500),
        label = "ScreenTransition"
    ) { screen ->
        when (screen) {
            "Home" -> HomeScreen(
                onNavigate = { route ->
                    if (route == "expenses") currentScreen = "Expenses"
                },
                onNavigateToScan = { currentScreen = "NewExpense" }
            )
            "Expenses" -> com.example.reimbursementmanagement.Main_Ui.ExpensesScreen(
                onNavigateToHome = { currentScreen = "Home" },
                onNavigateToScan = { currentScreen = "NewExpense" },
                onItemClick = { currentScreen = "ExpenseDetail" }
            )
            "NewExpense" -> NewExpenseScreen(
                onBackClick = { currentScreen = "Home" },
                onSubmitSuccess = { currentScreen = "ExpenseDetail" }
            )
            "ExpenseDetail" -> com.example.reimbursementmanagement.Main_Ui.ExpenseDetailScreen(
                onBackClick = { currentScreen = "Expenses" }
            )
        }
    }
}