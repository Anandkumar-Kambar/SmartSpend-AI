package com.example.smartspendai.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.smartspendai.model.Expense

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(expenses: List<Expense>) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Spending History", fontWeight = FontWeight.Bold) }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            ExpenseHistoryList(expenses = expenses, modifier = Modifier.fillMaxSize())
        }
    }
}
