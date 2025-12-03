package com.example.healthybites.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.healthybites.R
import com.example.healthybites.models.FoodItem
import com.example.healthybites.utils.CartManager

class MenuAdapter(private val context: Context, private var foodList: MutableList<FoodItem>) :
    RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_menu_row, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item: FoodItem = foodList[position]

        holder.tvCode.text = item.id
        holder.tvName.text = item.name
        holder.tvDesc.text = item.description
        holder.tvPrice.text = String.format("RM %.2f", item.price)

        // Load Image using Glide
        if (item.imageUrl != null && item.imageUrl!!.isNotEmpty()) {
            com.bumptech.glide.Glide.with(context)
                .load(item.imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_delete)
                .into(holder.imgFood)
        }

        holder.btnAdd.setOnClickListener {
            CartManager.addItem(item)
            Toast.makeText(context, "Added " + item.name + " to Cart", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int {
        return foodList.size
    }

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvCode: TextView = itemView.findViewById(R.id.tvFoodCode)
        var tvName: TextView = itemView.findViewById(R.id.tvFoodName)
        var tvDesc: TextView = itemView.findViewById(R.id.tvFoodDesc)
        var tvPrice: TextView = itemView.findViewById(R.id.tvFoodPrice)
        var btnAdd: Button = itemView.findViewById(R.id.btnAddCart)
        var imgFood: ImageView = itemView.findViewById(R.id.imgFood)
    }
}