package com.example.healthybites.models

class FoodItem {
    // 1. Properties (Public so Firebase and Adapter can access them)
    var id: String? = null
    var name: String? = null
    var description: String? = null
    var price: Double = 0.0
    var imageUrl: String? = null

    // 2. Empty Constructor (REQUIRED for Firebase)
    constructor()

    // 3. Full Constructor (For manual creation)
    constructor(
        id: String?,
        name: String?,
        description: String?,
        price: Double,
        imageUrl: String?
    ) {
        this.id = id
        this.name = name
        this.description = description
        this.price = price
        this.imageUrl = imageUrl
    }
}