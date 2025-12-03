package com.example.healthybites.utils

import com.example.healthybites.models.FoodItem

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
        var total = 0.0
        for (item in cartItems) {
            total += item.price
        }
        return total
    }

    // Clear cart (after checkout)
    fun clearCart() {
        cartItems.clear()
    }
}