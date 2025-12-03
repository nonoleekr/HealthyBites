package com.example.healthybites.models

class User {
    // Getters
    var uid: String? = null
        private set
    var name: String? = null
        private set
    var email: String? = null
        private set
    var phone: String? = null
        private set
    var profileImage: String? = null // We will store a URL or "default" here
        private set

    // ⚠️ CRITICAL: Empty constructor required for Firestore
    constructor()

    constructor(uid: String?, name: String?, email: String?, phone: String?) {
        this.uid = uid
        this.name = name
        this.email = email
        this.phone = phone
        this.profileImage = "default" // Set a placeholder initially
    }
}