package com.example.healthybites.activities

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybites.R
import com.example.healthybites.adapters.CartAdapter
import com.example.healthybites.utils.CartManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import java.util.Date
import java.util.HashMap

class CartActivity : AppCompatActivity() {

    private var recyclerCart: RecyclerView? = null
    private var tvTotal: TextView? = null
    private var btnCheckout: Button? = null
    private var adapter: CartAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        recyclerCart = findViewById(R.id.recyclerCart)
        tvTotal = findViewById(R.id.tvTotalAmount)
        btnCheckout = findViewById(R.id.btnCheckout)

        // Setup List
        recyclerCart?.layoutManager = LinearLayoutManager(this)

        // Initialize Adapter with Callback to update total when item is deleted
        adapter = CartAdapter(this, CartManager.getItems()) {
            updateTotal()
        }
        recyclerCart?.adapter = adapter

        // Initial total calculation
        updateTotal()

        btnCheckout?.setOnClickListener {
            if (CartManager.getItems().isEmpty()) {
                Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                placeOrder()
            }
        }
    }

    private fun updateTotal() {
        val total = CartManager.getTotalPrice()
        tvTotal?.text = String.format("RM %.2f", total)
    }

    private fun placeOrder() {
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) return

        val db = FirebaseFirestore.getInstance()

        val orderMap = HashMap<String, Any>()
        orderMap["userId"] = user.uid
        orderMap["totalAmount"] = CartManager.getTotalPrice()
        orderMap["date"] = Date()

        // --- SIMPLE LOGIC: Save only Names ---
        val itemNames = ArrayList<String>()
        for (item in CartManager.getItems()) {
            itemNames.add(item.name ?: "Unknown")
        }
        orderMap["items"] = itemNames
        // -------------------------------------

        db.collection("orders")
            .add(orderMap)
            .addOnSuccessListener {
                Toast.makeText(this, "Order Placed Successfully!", Toast.LENGTH_LONG).show()
                CartManager.clearCart()
                finish() // Close cart and return to menu
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Order Failed: " + e.message, Toast.LENGTH_SHORT).show()
            }
    }
}