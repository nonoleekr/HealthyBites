package com.example.healthybites.activities

import com.example.healthybites.R
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.healthybite.models.User
import com.example.healthybites.activities.LoginActivity
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.OnFailureListener
import com.google.android.gms.tasks.OnSuccessListener
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {
    private var etName: EditText? = null
    private var etPhone: EditText? = null
    private var etEmail: EditText? = null
    private var etPassword: EditText? = null
    private var btnRegister: Button? = null
    private var tvLoginLink: TextView? = null

    private var mAuth: FirebaseAuth? = null
    private var db: FirebaseFirestore? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        // Bind Views
        etName = findViewById<EditText?>(R.id.etName)
        etPhone = findViewById<EditText?>(R.id.etPhone)
        etEmail = findViewById<EditText?>(R.id.etEmail)
        etPassword = findViewById<EditText?>(R.id.etPassword)
        btnRegister = findViewById<Button?>(R.id.btnRegister)
        tvLoginLink = findViewById<TextView?>(R.id.tvLoginLink)

        // Handle Click
        btnRegister!!.setOnClickListener(View.OnClickListener { v: View? -> registerUser() })

        tvLoginLink!!.setOnClickListener(View.OnClickListener { v: View? ->
            startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
            finish()
        })
    }

    private fun registerUser() {
        val name = etName!!.getText().toString().trim { it <= ' ' }
        val phone = etPhone!!.getText().toString().trim { it <= ' ' }
        val email = etEmail!!.getText().toString().trim { it <= ' ' }
        val password = etPassword!!.getText().toString().trim { it <= ' ' }

        // 1. Validation
        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(phone) || TextUtils.isEmpty(email) || TextUtils.isEmpty(
                password
            )
        ) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT)
                .show()
            return
        }

        // 2. Create User in Firebase Auth
        mAuth!!.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(OnCompleteListener { task: Task<AuthResult?>? ->
                if (task!!.isSuccessful()) {
                    val firebaseUser = mAuth!!.getCurrentUser()
                    saveUserToFirestore(firebaseUser!!.getUid(), name, email, phone)
                } else {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Registration Failed: " + task.getException()!!.message,
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
    }

    private fun saveUserToFirestore(uid: String, name: String?, email: String?, phone: String?) {
        // Create User Object
        val newUser = User(uid, name, email, phone)

        // Save to "users" collection with the UID as the document ID
        db!!.collection("users").document(uid)
            .set(newUser)
            .addOnSuccessListener(OnSuccessListener { aVoid: Void? ->
                Toast.makeText(this@RegisterActivity, "Account Created!", Toast.LENGTH_SHORT).show()
                // Redirect to Main Menu
                startActivity(Intent(this@RegisterActivity, MainActivity::class.java))
                finish()
            })
            .addOnFailureListener(OnFailureListener { e: Exception? ->
                Toast.makeText(
                    this@RegisterActivity,
                    "Error saving details: " + e!!.message,
                    Toast.LENGTH_SHORT
                ).show()
            })
    }
}