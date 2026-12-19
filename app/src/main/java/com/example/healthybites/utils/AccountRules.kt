package com.example.healthybites.utils

/** Account form rules shared by sign-in, registration and the profile screen. */
object AccountRules {
    private const val MIN_PASSWORD_LENGTH = 6

    /** Every screen must clean passwords this way, or a saved one will not sign in again. */
    fun cleanPassword(input: String): String = input.trim { it <= ' ' }

    fun signInError(email: String, password: String): String? =
        if (email.isEmpty() || password.isEmpty()) "Please enter email and password" else null

    fun registrationError(name: String, phone: String, email: String, password: String): String? =
        if (listOf(name, phone, email, password).any { it.isEmpty() }) "Please fill all fields"
        else passwordError(password)

    fun passwordError(password: String): String? =
        if (password.length < MIN_PASSWORD_LENGTH) "Password must be at least $MIN_PASSWORD_LENGTH characters" else null
}
