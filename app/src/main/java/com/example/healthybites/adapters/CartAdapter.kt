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

class CartAdapter(
    private val context: Context,
    private val cartList: MutableList<FoodItem>,
    private val onCartChanged: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_cart_row, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartList[position]

        holder.tvCode.text = item.id
        holder.tvName.text = item.name
        holder.tvPrice.text = String.format("RM %.2f", item.price)

        holder.btnDelete.setOnClickListener {
            CartManager.removeItem(item)
            notifyDataSetChanged()
            onCartChanged()
        }
    }

    override fun getItemCount(): Int {
        return cartList.size
    }

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvCode: TextView = itemView.findViewById(R.id.tvCartItemCode)
        var tvName: TextView = itemView.findViewById(R.id.tvCartItemName)
        var tvPrice: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        var btnDelete: ImageView = itemView.findViewById(R.id.btnDelete)
    }
}