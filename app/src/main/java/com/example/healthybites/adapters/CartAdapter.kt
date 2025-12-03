package com.example.healthybites.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybites.R
import com.example.healthybites.models.FoodItem
import com.example.healthybites.utils.CartManager

// Updated constructor to accept a 'onItemClick' callback
class CartAdapter(
    private val context: Context,
    private val cartList: MutableList<FoodItem>,
    private val onCartChanged: () -> Unit // This is a "Callback" function
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_cart_row, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartList[position]
        holder.tvName.text = item.name
        holder.tvPrice.text = String.format("RM %.2f", item.price)

        // Delete Button
        holder.btnDelete.setOnClickListener {
            // 1. Remove from Data
            CartManager.removeItem(item)

            // 2. Refresh List
            notifyDataSetChanged()

            // 3. Tell Activity to update the Total Price text
            onCartChanged()
        }
    }

    override fun getItemCount(): Int {
        return cartList.size
    }

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvName: TextView = itemView.findViewById(R.id.tvCartItemName)
        var tvPrice: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        var btnDelete: ImageView = itemView.findViewById(R.id.btnDelete) // Find the delete button
    }
}