package com.example.healthybites.models

class FoodItem {
    // Getters
    var id: String? = null // Firestore Document ID
        private set
    var name: String? = null
        private set
    var description: String? = null
        private set
    var price: Double = 0.0
        private set
    var imageUrl: String? = null // We will use a placeholder URL for now
        private set

    // ⚠️ CRITICAL: Firebase needs an empty constructor
    constructor()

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