package com.example.healthybites.models

import java.util.Date

class Order {
    var orderId: String? = null
    var userId: String? = null
    var totalAmount: Double = 0.0
    var date: Date? = null
    var items: List<String>? = null

    // Empty constructor required for Firebase
    constructor()

    constructor(userId: String?, totalAmount: Double, date: Date?, items: List<String>?) {
        this.userId = userId
        this.totalAmount = totalAmount
        this.date = date
        this.items = items
    }
}