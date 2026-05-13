package com.example.hastakalashop

import androidx.compose.foundation.background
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
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

@Composable
fun BestSellerScreen(onBack: () -> Unit = {}) {

    val context = LocalContext.current
    val salesManager = remember { SalesManager(context) }

    // Get all items dynamically
    val allItems = remember { salesManager.getAllItems() }

    // Get sales data for all items
    val salesData = allItems.map { (item, color, _) ->
        val count = salesManager.getItemCount(item, color)
        Triple("$item-$color", count, color)
    }.filter { it.second > 0 }

    val totalCount = salesData.sumOf { it.second }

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
        // Top Bar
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
                    .size(40.dp)
                    .background(Color(0xFFEEEEFF), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("📊", fontSize = 20.sp)
            }

            Box(
                modifier = Modifier
                    .background(Color(0xFFEEEEFF), shape = RoundedCornerShape(20.dp))
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "Total: $totalCount",
                    color = Color(0xFF3333AA),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Best Sellers",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A2E),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Text(
            text = "Overview of your top selling products",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (totalCount == 0) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("📊", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No sales yet!",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                    Text(
                        text = "Go to Quick Bill and make a sale!",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Pie Chart
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Sales Distribution",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            AndroidView(
                                factory = { ctx ->
                                    PieChart(ctx).apply {
                                        val entries = salesData.map { (name, count, _) ->
                                            PieEntry(count.toFloat(), name)
                                        }
                                        val colors = salesData.map { (_, _, colorName) ->
                                            val colorValue = colorMap[colorName] ?: Color.Gray
                                            val r = (colorValue.red * 255).toInt()
                                            val g = (colorValue.green * 255).toInt()
                                            val b = (colorValue.blue * 255).toInt()
                                            android.graphics.Color.rgb(r, g, b)
                                        }
                                        val dataSet = PieDataSet(entries, "")
                                        dataSet.colors = colors
                                        dataSet.valueTextSize = 12f
                                        dataSet.valueTextColor = android.graphics.Color.WHITE
                                        this.data = PieData(dataSet)
                                        this.holeRadius = 45f
                                        this.transparentCircleRadius = 50f
                                        this.description.isEnabled = false
                                        this.legend.isEnabled = true
                                        invalidate()
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(300.dp)
                            )
                        }
                    }
                }

                // Top Products
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Top Products",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            salesData
                                .sortedByDescending { it.second }
                                .forEach { (name, count, colorName) ->
                                    val colorValue = colorMap[colorName] ?: Color.Gray
                                    val percent = if (totalCount > 0)
                                        (count * 100 / totalCount) else 0

                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(12.dp)
                                                .background(colorValue, CircleShape)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = name,
                                            modifier = Modifier.weight(1f),
                                            fontSize = 14.sp
                                        )
                                        Text(
                                            text = "$count sold ($percent%)",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = colorValue
                                        )
                                    }
                                    HorizontalDivider(
                                        modifier = Modifier.padding(vertical = 4.dp)
                                    )
                                }
                        }
                    }
                }
            }
        }
    }
}