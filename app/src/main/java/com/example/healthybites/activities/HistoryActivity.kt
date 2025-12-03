package com.example.healthybites.activities

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybites.R
import com.example.healthybites.adapters.HistoryAdapter
import com.example.healthybites.models.Order
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class HistoryActivity : AppCompatActivity() {

    private var recyclerHistory: RecyclerView? = null
    private var progressBar: ProgressBar? = null
    private var adapter: HistoryAdapter? = null
    private var orderList: MutableList<Order> = ArrayList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        recyclerHistory = findViewById(R.id.recyclerHistory)
        progressBar = findViewById(R.id.progressHistory)

        recyclerHistory?.layoutManager = LinearLayoutManager(this)

        // Connect the Adapter
        adapter = HistoryAdapter(this, orderList)
        recyclerHistory?.adapter = adapter

        // Setup Close/Back button if you have one in your XML (Optional)
        // If you don't have a back button in XML, the phone's back button works fine.

        fetchOrders()
    }

    private fun fetchOrders() {
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) {
            Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        progressBar?.visibility = View.VISIBLE
        val db = FirebaseFirestore.getInstance()

        // Query: Get orders for this user, sorted by date (Newest first)
        db.collection("orders")
            .whereEqualTo("userId", user.uid)
            .orderBy("date", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { result ->
                progressBar?.visibility = View.GONE
                orderList.clear()

                for (document in result) {
                    // Convert Firestore Document to Order Object
                    val order = document.toObject(Order::class.java)
                    // Manually set ID if needed for clicking (optional, usually handled inside object if saved correctly)
                    order.orderId = document.id
                    orderList.add(order)
                }

                if (orderList.isEmpty()) {
                    Toast.makeText(this, "No past orders found.", Toast.LENGTH_SHORT).show()
                } else {
                    adapter?.notifyDataSetChanged()
                }
            }
            .addOnFailureListener { e ->
                progressBar?.visibility = View.GONE
                // Note: If this fails with "FAILED_PRECONDITION", check Logcat for the Index creation link!
                Toast.makeText(this, "Error: " + e.message, Toast.LENGTH_LONG).show()
            }
    }
}