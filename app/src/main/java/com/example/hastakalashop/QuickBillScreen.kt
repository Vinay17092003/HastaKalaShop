package com.example.hastakalashop

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
fun QuickBillScreen(onBack: () -> Unit = {}) {

    val context = LocalContext.current
    val salesManager = remember { SalesManager(context) }

    // Get all items dynamically
    val allItems = remember { salesManager.getAllItems() }

    // Get unique item names
    val itemNames = remember { allItems.map { it.first }.distinct() }

    var selectedItem by remember { mutableStateOf(itemNames.firstOrNull() ?: "") }

    // Get colors for selected item
    val availableColors = remember(selectedItem) {
        allItems.filter { it.first == selectedItem }.map { it.second }
    }

    var selectedColor by remember(selectedItem) {
        mutableStateOf(availableColors.firstOrNull() ?: "")
    }

    // Get price automatically
    val currentPrice = remember(selectedItem, selectedColor) {
        salesManager.getItemPrice(selectedItem, selectedColor)
    }

    val colorMap = mapOf(
        "Red" to Color.Red,
        "Blue" to Color.Blue,
        "Green" to Color.Green,
        "Yellow" to Color(0xFFFFC107),
        "Pink" to Color(0xFFE91E63),
        "Purple" to Color(0xFF9C27B0),
        "Orange" to Color(0xFFFF5722),
        "White" to Color.LightGray,
        "Black" to Color.DarkGray
    )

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

        // Title
        Text(
            text = "Quick Bill",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A2E)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Select Item Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFFE8F0FF), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🛍️", fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Select Item",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Item buttons
                itemNames.chunked(3).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowItems.forEach { item ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(
                                        if (selectedItem == item) Color(0xFF1565C0)
                                        else Color(0xFFF0F0F0),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable { selectedItem = item }
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = item,
                                    color = if (selectedItem == item) Color.White
                                    else Color.DarkGray,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 13.sp
                                )
                            }
                        }
                        // Fill empty spaces
                        repeat(3 - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Select Color Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFFE8FFE8), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🎨", fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Select Color",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                availableColors.chunked(3).forEach { rowColors ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowColors.forEach { colorName ->
                            val colorValue = colorMap[colorName] ?: Color.Gray
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .border(
                                        width = if (selectedColor == colorName) 2.dp else 0.dp,
                                        color = if (selectedColor == colorName) colorValue
                                        else Color.Transparent,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .background(
                                        if (selectedColor == colorName)
                                            colorValue.copy(alpha = 0.1f)
                                        else Color(0xFFF0F0F0),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable { selectedColor = colorName }
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(14.dp)
                                            .background(colorValue, CircleShape)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = colorName,
                                        color = Color.DarkGray,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 13.sp
                                    )
                                }
                            }
                        }
                        // Fill empty spaces
                        repeat(3 - rowColors.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Auto Price Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE8F5E9)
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
                            .size(36.dp)
                            .background(Color(0xFF2E7D32), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("💰", fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Price",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF2E7D32)
                    )
                }
                Text(
                    text = "₹ ${currentPrice.toInt()}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color(0xFF2E7D32)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Save Bill Button
        Button(
            onClick = {
                if (selectedItem.isNotEmpty() && selectedColor.isNotEmpty()) {
                    salesManager.saveSale(selectedItem, selectedColor, currentPrice)
                    Toast.makeText(
                        context,
                        "✅ Sale Saved! $selectedItem - $selectedColor - ₹${currentPrice.toInt()}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1565C0)
            )
        ) {
            Text(
                text = "💾 Save Bill",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Selected Info Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFF0F0FF)
            )
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("📋", fontSize = 20.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Selected: ",
                    color = Color.Gray
                )
                Text(
                    text = "$selectedItem, $selectedColor — ₹${currentPrice.toInt()}",
                    color = Color(0xFF1565C0),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}