package com.example.healthybites.utils

import com.example.healthybites.models.FoodItem
import java.util.Date
import kotlin.math.roundToLong

object CartManager {
    // Stores items in memory
    private val cartItems: MutableList<FoodItem> = ArrayList()

    // Add item
    fun addItem(item: FoodItem) {
        cartItems.add(item)
    }

    // Remove item
    fun removeItem(item: FoodItem) {
        cartItems.remove(item)
    }

    // Get all items
    fun getItems(): MutableList<FoodItem> {
        return cartItems
    }

    // Calculate total price
    fun getTotalPrice(): Double {
        // Add whole sen, because adding decimal prices drifts (0.1 + 0.2 != 0.3)
        return cartItems.sumOf { (it.price * 100).roundToLong() } / 100.0
    }

    // Build the order document saved to Firestore
    fun createOrder(userId: String, date: Date): Map<String, Any> = mapOf(
        "userId" to userId,
        "totalAmount" to getTotalPrice(),
        "date" to date,
        "items" to cartItems.map { it.name ?: "Unknown" },
    )

    // Clear cart (after checkout or logout)
    fun clearCart() {
        cartItems.clear()
    }
}