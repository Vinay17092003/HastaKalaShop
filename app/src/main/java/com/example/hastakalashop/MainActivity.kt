package com.example.hastakalashop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hastakalashop.ui.theme.HastaKalaShopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HastaKalaShopTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf("home") }

    when (currentScreen) {
        "home" -> HomeScreen(onNavigate = { currentScreen = it })
        "quickbill" -> QuickBillScreen(onBack = { currentScreen = "home" })
        "bestseller" -> BestSellerScreen(onBack = { currentScreen = "home" })
        "stockalert" -> StockAlertScreen(onBack = { currentScreen = "home" })
        "incomelog" -> IncomeLogScreen(onBack = { currentScreen = "home" })
        "updateitems" -> UpdateItemsScreen(onBack = { currentScreen = "home" })
    }
}

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5FF))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        // Shop Icon Circle
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color.White, shape = CircleShape)
                .border(2.dp, Color(0xFFE0E0E0), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "🏪", fontSize = 40.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Title
        Text(
            text = "✨ Hasta-Kala Shop ✨",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A6E)
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Subtitle
        Text(
            text = "Manage your sales, stock and income with ease",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 2x2 Grid Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DashboardCard(
                modifier = Modifier.weight(1f),
                icon = "📝",
                title = "Quick Bill",
                description = "Create bills and record sales quickly",
                backgroundColor = Color(0xFFE8F0FF),
                titleColor = Color(0xFF1565C0),
                arrowColor = Color(0xFF1565C0),
                onClick = { onNavigate("quickbill") }
            )

            DashboardCard(
                modifier = Modifier.weight(1f),
                icon = "📊",
                title = "Best Seller",
                description = "View best selling products and analytics",
                backgroundColor = Color(0xFFE8F5E9),
                titleColor = Color(0xFF2E7D32),
                arrowColor = Color(0xFF2E7D32),
                onClick = { onNavigate("bestseller") }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DashboardCard(
                modifier = Modifier.weight(1f),
                icon = "⚠️",
                title = "Stock Alert",
                description = "Check low stock products and alerts",
                backgroundColor = Color(0xFFFFF3E0),
                titleColor = Color(0xFFE65100),
                arrowColor = Color(0xFFE65100),
                onClick = { onNavigate("stockalert") }
            )

            DashboardCard(
                modifier = Modifier.weight(1f),
                icon = "💰",
                title = "Income Log",
                description = "View income logs and daily summary",
                backgroundColor = Color(0xFFF3E5F5),
                titleColor = Color(0xFF6A1B9A),
                arrowColor = Color(0xFF6A1B9A),
                onClick = { onNavigate("incomelog") }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Update Items — Full Width Card
        DashboardCard(
            modifier = Modifier.fillMaxWidth(),
            icon = "✏️",
            title = "Update Items",
            description = "Add, edit or remove products and prices",
            backgroundColor = Color(0xFFE8F5E9),
            titleColor = Color(0xFF1B5E20),
            arrowColor = Color(0xFF1B5E20),
            onClick = { onNavigate("updateitems") }
        )
    }
}

@Composable
fun DashboardCard(
    modifier: Modifier = Modifier,
    icon: String,
    title: String,
    description: String,
    backgroundColor: Color,
    titleColor: Color,
    arrowColor: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(160.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        ),
        onClick = onClick
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Column {
                Text(
                    text = icon,
                    fontSize = 36.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    color = titleColor,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(32.dp)
                    .background(arrowColor, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "➤", color = Color.White, fontSize = 14.sp)
            }
        }
    }
}