package com.example.hastakalashop

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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

data class StockItem(
    val name: String,
    val color: String,
    val quantity: Int,
    val icon: String
)

@Composable
fun StockAlertScreen(onBack: () -> Unit = {}) {

    val context = LocalContext.current
    val salesManager = remember { SalesManager(context) }

    var selectedFilter by remember { mutableStateOf("All Items") }
    var showFilterMenu by remember { mutableStateOf(false) }

    // Get all items dynamically
    val allItems = remember { salesManager.getAllItems() }

    // Build stock list from all items
    val stockList = allItems.map { (item, color, _) ->
        val icon = when (item) {
            "Bag" -> "👜"
            "Keychain" -> "🔑"
            "Wallet" -> "👛"
            else -> "🛍️"
        }
        StockItem(
            item,
            color,
            maxOf(0, 10 - salesManager.getItemCount(item, color)),
            icon
        )
    }

    // Get unique item names for filter
    val filterOptions = listOf("All Items") + allItems.map { it.first }.distinct()

    val filteredList = if (selectedFilter == "All Items") {
        stockList
    } else {
        stockList.filter { it.name == selectedFilter }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FF))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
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

            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(Color(0xFFFFF3E0), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("⚠️", fontSize = 22.sp)
            }

            Box {
                Box(
                    modifier = Modifier
                        .background(Color(0xFFEEEEFF), shape = RoundedCornerShape(20.dp))
                        .clickable { showFilterMenu = true }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("≡ ", color = Color(0xFF3333AA))
                        Text(
                            text = selectedFilter,
                            color = Color(0xFF3333AA),
                            fontWeight = FontWeight.Medium
                        )
                        Text(" ⌄", color = Color(0xFF3333AA))
                    }
                }

                DropdownMenu(
                    expanded = showFilterMenu,
                    onDismissRequest = { showFilterMenu = false }
                ) {
                    filterOptions.forEach { filter ->
                        DropdownMenuItem(
                            text = { Text(filter) },
                            onClick = {
                                selectedFilter = filter
                                showFilterMenu = false
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Stock Alert",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A2E),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Text(
            text = "Low stock items that need your attention",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filteredList) { item ->
                val isLowStock = item.quantity <= 2
                val borderColor = if (isLowStock) Color.Red else Color.Green
                val bgColor = if (isLowStock) Color(0xFFFFF0F0) else Color(0xFFF0FFF0)
                val stockColor = if (isLowStock) Color.Red else Color.Green

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = bgColor),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(
                                width = 3.dp,
                                color = borderColor,
                                shape = RoundedCornerShape(
                                    topStart = 16.dp,
                                    bottomStart = 16.dp
                                )
                            )
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .background(bgColor.copy(alpha = 0.5f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(item.icon, fontSize = 28.sp)
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${item.name} - ${item.color}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color(0xFF1A1A2E)
                            )
                            Text(
                                text = "Stock: ${item.quantity}",
                                color = Color.Gray,
                                fontSize = 14.sp
                            )
                            if (isLowStock) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(
                                    modifier = Modifier
                                        .background(
                                            Color(0xFFFFEEEE),
                                            RoundedCornerShape(8.dp)
                                        )
                                        .border(
                                            1.dp,
                                            Color.Red,
                                            RoundedCornerShape(8.dp)
                                        )
                                        .padding(
                                            horizontal = 8.dp,
                                            vertical = 4.dp
                                        )
                                ) {
                                    Text(
                                        text = "⚠️ Low Stock!",
                                        color = Color.Red,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }

                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(
                                    horizontal = 16.dp,
                                    vertical = 8.dp
                                ),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = "${item.quantity}",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = stockColor
                                )
                                Text(
                                    text = "In Stock",
                                    fontSize = 12.sp,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}