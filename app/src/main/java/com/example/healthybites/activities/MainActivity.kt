package com.example.healthybites.activities

import com.example.healthybites.R
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybites.adapters.MenuAdapter
import com.example.healthybites.models.FoodItem
import com.example.healthybites.activities.LoginActivity
import com.google.android.gms.tasks.OnCompleteListener
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.QuerySnapshot

class MainActivity : AppCompatActivity() {
    private var recyclerView: RecyclerView? = null
    private var adapter: MenuAdapter? = null
    private var foodList: MutableList<FoodItem?>? = null
    private var progressBar: ProgressBar? = null
    private var db: FirebaseFirestore? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Firebase
        db = FirebaseFirestore.getInstance()

        // Bind Views
        recyclerView = findViewById<RecyclerView?>(R.id.recyclerViewMenu)
        progressBar = findViewById<ProgressBar?>(R.id.progressBar)


        // Setup Logout Button
        findViewById<View?>(R.id.btnLogout).setOnClickListener(View.OnClickListener { v: View? ->
            FirebaseAuth.getInstance().signOut()
            startActivity(Intent(this@MainActivity, LoginActivity::class.java))
            finish()
        })

        // Setup RecyclerView
        recyclerView!!.setLayoutManager(LinearLayoutManager(this))
        foodList = ArrayList<FoodItem?>()
        adapter = MenuAdapter(this, foodList)
        recyclerView!!.setAdapter(adapter)

        // Load Data
        fetchMenuItems()
    }

    private fun fetchMenuItems() {
        progressBar!!.setVisibility(View.VISIBLE)

        db!!.collection("menu_items")
            .get()
            .addOnCompleteListener(OnCompleteListener { task: Task<QuerySnapshot?>? ->
                progressBar!!.setVisibility(View.GONE)
                if (task!!.isSuccessful()) {
                    foodList!!.clear()
                    for (document in task.getResult()!!) {
                        // Convert Firestore doc to Java Object
                        val item: FoodItem = document.toObject<FoodItem?>(FoodItem::class.java)
                        foodList!!.add(item)
                    }

                    // If DB is empty, seed it with dummy data
                    if (foodList!!.isEmpty()) {
                        seedDatabase()
                    } else {
                        adapter.notifyDataSetChanged()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Error loading menu", Toast.LENGTH_SHORT)
                        .show()
                }
            })
    }

    // Temporary helper to fill your empty database
    private fun seedDatabase() {
        Toast.makeText(this, "Seeding Database...", Toast.LENGTH_SHORT).show()

        val dummyItems: MutableList<FoodItem> = ArrayList<FoodItem>()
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
            db!!.collection("menu_items").document(item.getId()).set(item)
        }

        // Refresh after adding
        fetchMenuItems()
    }
}