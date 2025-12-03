package com.example.healthybites.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybites.R
import com.example.healthybites.adapters.MenuAdapter
import com.example.healthybites.models.FoodItem
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {
    // 1. Defined variables as nullable types, initialized to null
    private var recyclerView: RecyclerView? = null
    private var adapter: MenuAdapter? = null

    // 2. FIX: Defined foodList as a MutableList of NON-NULL items
    private var foodList: MutableList<FoodItem> = ArrayList()
    private var progressBar: ProgressBar? = null
    private var db: FirebaseFirestore? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Firebase
        db = FirebaseFirestore.getInstance()

        // Bind Views
        recyclerView = findViewById(R.id.recyclerViewMenu)
        progressBar = findViewById(R.id.progressBar)

        // Setup Logout Button
        findViewById<View>(R.id.btnLogout).setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            startActivity(Intent(this@MainActivity, LoginActivity::class.java))
            finish()
        }

        // Setup RecyclerView
        recyclerView?.layoutManager = LinearLayoutManager(this)

        adapter = MenuAdapter(this, foodList)
        recyclerView?.adapter = adapter

        // Setup View Cart Button
        findViewById<View>(R.id.btnViewCart).setOnClickListener {
            // Check if cart is empty before going (Optional)
            if (com.example.healthybites.utils.CartManager.getItems().isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, CartActivity::class.java))
            }
        }

        // Load Data
        fetchMenuItems()
    }

    private fun fetchMenuItems() {
        progressBar?.visibility = View.VISIBLE

        db?.collection("menu_items")
            ?.get()
            ?.addOnCompleteListener { task ->
                progressBar?.visibility = View.GONE
                if (task.isSuccessful) {
                    foodList.clear()

                    // 4. FIX: Safely iterate and check for nulls
                    val result = task.result
                    if (result != null) {
                        for (document in result) {
                            val item = document.toObject(FoodItem::class.java)
                            // Only add if conversion was successful (not null)
                            foodList.add(item)
                        }
                    }

                    // If DB is empty, seed it with dummy data
                    if (foodList.isEmpty()) {
                        seedDatabase()
                    } else {
                        // 5. FIX: Use Safe Call (?.) on adapter
                        adapter?.notifyDataSetChanged()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Error loading menu", Toast.LENGTH_SHORT)
                        .show()
                }
            }
    }

    // Temporary helper to fill your empty database
    private fun seedDatabase() {
        Toast.makeText(this, "Seeding Database...", Toast.LENGTH_SHORT).show()

        val dummyItems = ArrayList<FoodItem>()
        dummyItems.add(
            FoodItem(
                "F001",
                "Chicken Salad",
                "Grilled chicken with fresh greens",
                12.50,
                ""
            )
        )
        dummyItems.add(FoodItem("F002", "Berry Smoothie", "Mixed berries with yogurt", 8.00, ""))
        dummyItems.add(
            FoodItem(
                "F003",
                "Club Sandwich",
                "Whole wheat bread with turkey",
                10.00,
                ""
            )
        )
        dummyItems.add(FoodItem("F004", "Greek Yogurt", "Served with honey and nuts", 6.50, ""))
        dummyItems.add(FoodItem("F005", "Green Tea", "Refreshing iced green tea", 4.00, ""))

        for (item in dummyItems) {
            // 6. FIX: item.id is nullable, so we check it before using it as a Document ID
            val itemId = item.id
            if (itemId != null) {
                db?.collection("menu_items")?.document(itemId)?.set(item)
            }
        }

        // Refresh after adding
        fetchMenuItems()
    }
}