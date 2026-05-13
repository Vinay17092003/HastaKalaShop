package com.example.hastakalashop

import android.content.Context
import android.content.SharedPreferences
import java.util.Calendar
import org.json.JSONArray
import org.json.JSONObject

class SalesManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("sales_data", Context.MODE_PRIVATE)

    // Default items
    private val defaultItems = listOf(
        Triple("Bag", "Red", 300.0),
        Triple("Bag", "Blue", 450.0),
        Triple("Bag", "Green", 350.0),
        Triple("Bag", "Yellow", 250.0),
        Triple("Keychain", "Red", 60.0),
        Triple("Keychain", "Blue", 100.0),
        Triple("Keychain", "Green", 80.0),
        Triple("Keychain", "Yellow", 50.0),
        Triple("Wallet", "Red", 400.0),
        Triple("Wallet", "Blue", 450.0),
        Triple("Wallet", "Green", 300.0),
        Triple("Wallet", "Yellow", 250.0)
    )

    // Save a sale
    fun saveSale(item: String, color: String, price: Double) {
        val editor = prefs.edit()
        val today = getTodayKey()
        val weekKey = getWeekKey()
        val monthKey = getMonthKey()

        val key = "${item}_${color}_count"
        val currentCount = prefs.getInt(key, 0)
        editor.putInt(key, currentCount + 1)

        val todayIncome = prefs.getFloat("income_$today", 0f)
        editor.putFloat("income_$today", todayIncome + price.toFloat())

        val weekIncome = prefs.getFloat("income_week_$weekKey", 0f)
        editor.putFloat("income_week_$weekKey", weekIncome + price.toFloat())

        val monthIncome = prefs.getFloat("income_month_$monthKey", 0f)
        editor.putFloat("income_month_$monthKey", monthIncome + price.toFloat())

        val totalSales = prefs.getInt("total_sales", 0)
        editor.putInt("total_sales", totalSales + 1)

        editor.apply()
    }

    // Get all items — excluding deleted ones
    fun getAllItems(): List<Triple<String, String, Double>> {
        val deletedItems = getDeletedItems()
        val filteredDefaults = defaultItems.filter { (item, color, _) ->
            "${item}_${color}" !in deletedItems
        }
        val customItems = getCustomItems()
        return filteredDefaults + customItems
    }

    // Get custom items from SharedPreferences
    fun getCustomItems(): List<Triple<String, String, Double>> {
        val json = prefs.getString("custom_items", "[]") ?: "[]"
        val result = mutableListOf<Triple<String, String, Double>>()
        try {
            val array = JSONArray(json)
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                result.add(
                    Triple(
                        obj.getString("item"),
                        obj.getString("color"),
                        obj.getDouble("price")
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return result
    }

    // Add new custom item
    fun addCustomItem(item: String, color: String, price: Double) {
        val currentItems = getCustomItems().toMutableList()
        currentItems.add(Triple(item, color, price))
        saveCustomItems(currentItems)
    }

    // Delete custom item
    fun deleteCustomItem(item: String, color: String) {
        val currentItems = getCustomItems().toMutableList()
        currentItems.removeAll { it.first == item && it.second == color }
        saveCustomItems(currentItems)
    }

    // Delete any item (default or custom)
    fun deleteAnyItem(item: String, color: String) {
        // Remove from custom items if custom
        val customItems = getCustomItems().toMutableList()
        val wasCustom = customItems.removeAll {
            it.first == item && it.second == color
        }
        if (wasCustom) {
            saveCustomItems(customItems)
        }
        // Add to deleted items list
        val deletedItems = getDeletedItems().toMutableList()
        if ("${item}_${color}" !in deletedItems) {
            deletedItems.add("${item}_${color}")
            prefs.edit().putString(
                "deleted_items",
                deletedItems.joinToString(",")
            ).apply()
        }
    }

    // Get deleted items list
    fun getDeletedItems(): List<String> {
        val deleted = prefs.getString("deleted_items", "") ?: ""
        return if (deleted.isEmpty()) emptyList()
        else deleted.split(",")
    }

    // Update price of any item
    fun updateItemPrice(item: String, color: String, newPrice: Double) {
        val currentItems = getCustomItems().toMutableList()
        val index = currentItems.indexOfFirst { it.first == item && it.second == color }
        if (index != -1) {
            currentItems[index] = Triple(item, color, newPrice)
            saveCustomItems(currentItems)
        }
    }

    // Save custom items to SharedPreferences
    private fun saveCustomItems(items: List<Triple<String, String, Double>>) {
        val array = JSONArray()
        items.forEach { (item, color, price) ->
            val obj = JSONObject()
            obj.put("item", item)
            obj.put("color", color)
            obj.put("price", price)
            array.put(obj)
        }
        prefs.edit().putString("custom_items", array.toString()).apply()
    }

    // Get price of item
    fun getItemPrice(item: String, color: String): Double {
        val allItems = getAllItems()
        return allItems.find { it.first == item && it.second == color }?.third ?: 0.0
    }

    // Get today income
    fun getTodayIncome(): Double {
        val today = getTodayKey()
        return prefs.getFloat("income_$today", 0f).toDouble()
    }

    // Get weekly income
    fun getWeeklyIncome(): Double {
        val weekKey = getWeekKey()
        return prefs.getFloat("income_week_$weekKey", 0f).toDouble()
    }

    // Get monthly income
    fun getMonthlyIncome(): Double {
        val monthKey = getMonthKey()
        return prefs.getFloat("income_month_$monthKey", 0f).toDouble()
    }

    // Get item count
    fun getItemCount(item: String, color: String): Int {
        val key = "${item}_${color}_count"
        return prefs.getInt(key, 0)
    }

    // Get total sales
    fun getTotalSales(): Int {
        return prefs.getInt("total_sales", 0)
    }

    // Today key
    private fun getTodayKey(): String {
        val cal = Calendar.getInstance()
        return "${cal.get(Calendar.YEAR)}_${cal.get(Calendar.MONTH)}_${cal.get(Calendar.DAY_OF_MONTH)}"
    }

    // Week key
    private fun getWeekKey(): String {
        val cal = Calendar.getInstance()
        return "${cal.get(Calendar.YEAR)}_${cal.get(Calendar.WEEK_OF_YEAR)}"
    }

    // Month key
    private fun getMonthKey(): String {
        val cal = Calendar.getInstance()
        return "${cal.get(Calendar.YEAR)}_${cal.get(Calendar.MONTH)}"
    }

    // Clear all data
    fun clearAllData() {
        prefs.edit().clear().apply()
    }
}