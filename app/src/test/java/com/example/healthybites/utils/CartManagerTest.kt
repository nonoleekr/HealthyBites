package com.example.healthybites.utils

import com.example.healthybites.models.FoodItem
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Date

class CartManagerTest {
    private val salad = FoodItem("F001", "Chicken Salad", "", 12.50, "")
    private val tea = FoodItem("F005", "Green Tea", "", 4.00, "")

    @After
    fun emptyCart() = CartManager.clearCart()

    @Test
    fun totalCountsEveryPortion() {
        CartManager.addItem(salad)
        CartManager.addItem(tea)
        CartManager.addItem(salad)
        assertEquals(29.00, CartManager.getTotalPrice(), 0.0)
    }

    @Test
    fun totalIsExactToTheSen() {
        repeat(3) { CartManager.addItem(FoodItem("F9", "Mint", "", 0.10, "")) }
        assertEquals(0.30, CartManager.getTotalPrice(), 0.0)
    }

    @Test
    fun removingOnePortionKeepsTheOther() {
        CartManager.addItem(salad)
        CartManager.addItem(salad)
        CartManager.removeItem(salad)
        assertEquals(listOf(salad), CartManager.getItems())
    }

    @Test
    fun clearingLeavesNothingToOrder() {
        CartManager.addItem(salad)
        CartManager.clearCart()
        assertTrue(CartManager.getItems().isEmpty())
        assertEquals(0.0, CartManager.getTotalPrice(), 0.0)
    }

    @Test
    fun orderKeepsItsContentsAfterTheCartIsCleared() {
        val date = Date(0)
        CartManager.addItem(salad)
        CartManager.addItem(FoodItem("F010", null, "", 1.00, ""))
        val order = CartManager.createOrder("user-1", date)
        CartManager.clearCart()
        assertEquals(
            mapOf(
                "userId" to "user-1",
                "totalAmount" to 13.50,
                "date" to date,
                "items" to listOf("Chicken Salad", "Unknown"),
            ),
            order,
        )
    }
}
