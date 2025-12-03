package com.example.healthybites.adapters

import android.content.Context
import android.text.format.DateFormat
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybites.R
import com.example.healthybites.models.Order

class HistoryAdapter(private val context: Context, private val orderList: List<Order>) :
    RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_history_row, parent, false)
        return HistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val order = orderList[position]

        // Format Date (e.g., "Dec 03, 10:00 AM")
        val dateString = DateFormat.format("MMM dd, yyyy - hh:mm aa", order.date).toString()
        holder.tvDate.text = "Date: $dateString"

        // Format Items List
        if (order.items != null) {
            holder.tvItems.text = order.items!!.joinToString(", ")
        }

        // Format Total
        holder.tvTotal.text = String.format("Total: RM %.2f", order.totalAmount)
    }

    override fun getItemCount(): Int {
        return orderList.size
    }

    class HistoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvDate: TextView = itemView.findViewById(R.id.tvOrderDate)
        var tvItems: TextView = itemView.findViewById(R.id.tvOrderItems)
        var tvTotal: TextView = itemView.findViewById(R.id.tvOrderTotal)
    }
}