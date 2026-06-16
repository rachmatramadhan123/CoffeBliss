package com.example.coffeebliss.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class RewardItem(val name: String, val points: Int)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RewardScreen(
    viewModel: CoffeeViewModel,
    onBack: () -> Unit
) {
    val member by viewModel.selectedMember.collectAsState()
    val rewards = listOf(
        RewardItem("Espresso", 50),
        RewardItem("Cappuccino", 100),
        RewardItem("Latte Gratis", 150)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("REWARDS") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1B3C2B),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Points Summary
            Surface(
                color = Color(0xFFFFF8E1),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Total Points Anda", fontWeight = FontWeight.Medium)
                    Text(
                        "${member?.points ?: 0}",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B3C2B)
                    )
                }
            }

            LazyColumn {
                items(rewards) { reward ->
                    ListItem(
                        headlineContent = { Text(reward.name, fontWeight = FontWeight.Bold) },
                        supportingContent = { Text("${reward.points} Poin") },
                        leadingContent = {
                            Icon(Icons.Default.Coffee, contentDescription = null, tint = Color(0xFF795548))
                        },
                        trailingContent = {
                            Button(
                                onClick = { viewModel.redeemReward(reward.points) },
                                enabled = (member?.points ?: 0) >= reward.points,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF1B3C2B),
                                    disabledContainerColor = Color.LightGray
                                )
                            ) {
                                Text("Redeem")
                            }
                        }
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}
