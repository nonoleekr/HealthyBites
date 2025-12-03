package com.example.healthybites.activities

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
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
        adapter = HistoryAdapter(this, orderList)
        recyclerHistory?.adapter = adapter

        fetchOrders()
    }

    private fun fetchOrders() {
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) return

        progressBar?.visibility = View.VISIBLE
        val db = FirebaseFirestore.getInstance()

        // Query: Get orders where 'userId' matches current user, sort by date descending
        db.collection("orders")
            .whereEqualTo("userId", user.uid)
            .orderBy("date", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { result ->
                progressBar?.visibility = View.GONE
                orderList.clear()
                for (document in result) {
                    val order = document.toObject(Order::class.java)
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
                Toast.makeText(this, "Error: " + e.message, Toast.LENGTH_SHORT).show()
            }
    }
}