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
import com.example.healthybites.activities.RegisterActivity
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {
    private var etEmail: EditText? = null
    private var etPassword: EditText? = null
    private var btnLogin: Button? = null
    private var tvRegisterLink: TextView? = null
    private var mAuth: FirebaseAuth? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        // Check if user is already logged in
        mAuth = FirebaseAuth.getInstance()
        if (mAuth!!.getCurrentUser() != null) {
            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
            finish()
        }

        setContentView(R.layout.activity_login)

        // Bind Views
        etEmail = findViewById<EditText?>(R.id.etLoginEmail)
        etPassword = findViewById<EditText?>(R.id.etLoginPassword)
        btnLogin = findViewById<Button?>(R.id.btnLogin)
        tvRegisterLink = findViewById<TextView?>(R.id.tvRegisterLink)

        // Click Listeners
        btnLogin!!.setOnClickListener(View.OnClickListener { v: View? -> loginUser() })

        tvRegisterLink!!.setOnClickListener(View.OnClickListener { v: View? ->
            startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
            finish() // Close login so back button doesn't return here
        })
    }

    private fun loginUser() {
        val email = etEmail!!.getText().toString().trim { it <= ' ' }
        val password = etPassword!!.getText().toString().trim { it <= ' ' }

        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
            return
        }

        mAuth!!.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(OnCompleteListener { task: Task<AuthResult?>? ->
                if (task!!.isSuccessful()) {
                    Toast.makeText(this@LoginActivity, "Login Successful", Toast.LENGTH_SHORT)
                        .show()
                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Authentication Failed.", Toast.LENGTH_SHORT)
                        .show()
                }
            })
    }
}