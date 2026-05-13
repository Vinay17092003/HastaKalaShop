package com.example.hastakalashop

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IncomeLogScreen(onBack: () -> Unit = {}) {

    val context = LocalContext.current
    val salesManager = remember { SalesManager(context) }

    val todayIncome = salesManager.getTodayIncome()
    val weeklyIncome = salesManager.getWeeklyIncome()
    val monthlyIncome = salesManager.getMonthlyIncome()
    val totalSales = salesManager.getTotalSales()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FF))
            .padding(16.dp)
    ) {
        // Back Button
        Box(
            modifier = Modifier
                .background(Color(0xFFEEEEFF), shape = RoundedCornerShape(20.dp))
                .clickable { onBack() }
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "< Back",
                color = Color(0xFF3333AA),
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Income Log",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A2E)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Today Income Card
        IncomeCard(
            icon = "📅",
            iconBg = Color(0xFF1565C0),
            title = "Today",
            subtitle = "Resets every day automatically",
            amount = todayIncome,
            cardBg = Color(0xFFE3F2FD),
            textColor = Color(0xFF1565C0)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Weekly Income Card
        IncomeCard(
            icon = "📊",
            iconBg = Color(0xFF2E7D32),
            title = "This Week",
            subtitle = "Weekly income total",
            amount = weeklyIncome,
            cardBg = Color(0xFFE8F5E9),
            textColor = Color(0xFF2E7D32)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Monthly Income Card
        IncomeCard(
            icon = "💰",
            iconBg = Color(0xFF6A1B9A),
            title = "This Month",
            subtitle = "Monthly income total",
            amount = monthlyIncome,
            cardBg = Color(0xFFF3E5F5),
            textColor = Color(0xFF6A1B9A)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Total Sales Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF3E0)
            ),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Color(0xFFE65100), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🛍️", fontSize = 22.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Total Sales",
                            color = Color(0xFFE65100),
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "All time items sold",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    }
                }
                Text(
                    text = "$totalSales items",
                    color = Color(0xFFE65100),
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp
                )
            }
        }
    }
}

@Composable
fun IncomeCard(
    icon: String,
    iconBg: Color,
    title: String,
    subtitle: String,
    amount: Double,
    cardBg: Color,
    textColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(iconBg, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(icon, fontSize = 22.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = title,
                        color = textColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                    Text(
                        text = subtitle,
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }
            Text(
                text = "₹ ${"%.2f".format(amount)}",
                color = textColor,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp
            )
        }
    }
}