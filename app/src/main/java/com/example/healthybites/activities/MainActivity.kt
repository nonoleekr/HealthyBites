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
import com.example.healthybites.utils.CartManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : AppCompatActivity() {
    private var recyclerView: RecyclerView? = null
    private var adapter: MenuAdapter? = null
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

        // 1. Setup History Button
        findViewById<View>(R.id.btnHistory).setOnClickListener {
            startActivity(Intent(this@MainActivity, HistoryActivity::class.java))
        }

        // 2. Setup Logout Button
        findViewById<View>(R.id.btnLogout).setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            // The next person to sign in must not inherit this cart
            CartManager.clearCart()
            startActivity(Intent(this@MainActivity, LoginActivity::class.java))
            finish()
        }

        // 3. Setup View Cart Button
        findViewById<View>(R.id.btnViewCart).setOnClickListener {
            if (CartManager.getItems().isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show()
            } else {
                startActivity(Intent(this, CartActivity::class.java))
            }
        }

        // 4. Setup Profile Button
        findViewById<View>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // 5. Setup RecyclerView
        recyclerView?.layoutManager = LinearLayoutManager(this)
        adapter = MenuAdapter(this, foodList)
        recyclerView?.adapter = adapter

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

                    val result = task.result
                    if (result != null) {
                        for (document in result) {
                            val item = document.toObject(FoodItem::class.java)
                            foodList.add(item)
                        }
                    }

                    if (foodList.isEmpty()) {
                        seedDatabase()
                    } else {
                        adapter?.notifyDataSetChanged()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Error loading menu", Toast.LENGTH_SHORT)
                        .show()
                }
            }
    }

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
            val itemId = item.id
            if (itemId != null) {
                db?.collection("menu_items")?.document(itemId)?.set(item)
            }
        }
        fetchMenuItems()
    }
}