package com.example.healthybites.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.healthybites.R
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileActivity : AppCompatActivity() {

    private var etName: EditText? = null
    private var etPhone: EditText? = null
    private var etPassword: EditText? = null
    private var btnSave: Button? = null
    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        etName = findViewById(R.id.etProfileName)
        etPhone = findViewById(R.id.etProfilePhone)
        etPassword = findViewById(R.id.etProfilePassword)
        btnSave = findViewById(R.id.btnSaveProfile)

        loadUserData()

        btnSave?.setOnClickListener {
            updateProfile()
        }
    }

    private fun loadUserData() {
        val userId = auth.currentUser?.uid ?: return

        db.collection("users").document(userId).get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    etName?.setText(document.getString("name"))
                    etPhone?.setText(document.getString("phone"))
                }
            }
            .addOnFailureListener {
                Toast.makeText(this, "Failed to load profile", Toast.LENGTH_SHORT).show()
            }
    }

    private fun updateProfile() {
        val userId = auth.currentUser?.uid ?: return
        val newName = etName?.text.toString()
        val newPhone = etPhone?.text.toString()
        val newPassword = etPassword?.text.toString()

        // 1. Update Firestore Data
        val userMap = mapOf(
            "name" to newName,
            "phone" to newPhone
        )

        db.collection("users").document(userId).update(userMap)
            .addOnSuccessListener {
                Toast.makeText(this, "Profile Updated!", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(this, "Error updating profile", Toast.LENGTH_SHORT).show()
            }

        // 2. Update Password (if entered)
        if (newPassword.isNotEmpty()) {
            if (newPassword.length >= 6) {
                auth.currentUser?.updatePassword(newPassword)
                    ?.addOnSuccessListener {
                        Toast.makeText(this, "Password Updated!", Toast.LENGTH_SHORT).show()
                    }
                    ?.addOnFailureListener { e ->
                        Toast.makeText(
                            this,
                            "Password Update Failed: " + e.message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            } else {
                Toast.makeText(this, "Password must be 6+ chars", Toast.LENGTH_SHORT).show()
            }
        }
    }
}