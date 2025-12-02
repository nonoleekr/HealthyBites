package com.example.healthybites.adapters

import com.example.healthybites.R
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.healthybites.models.FoodItem
import java.lang.String
import kotlin.Int

class MenuAdapter(private val context: Context?, foodList: MutableList<FoodItem>) :
    RecyclerView.Adapter<MenuAdapter.MenuViewHolder?>() {
    private val foodList: MutableList<FoodItem>

    init {
        this.foodList = foodList
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view: View = LayoutInflater.from(context).inflate(R.layout.item_menu_row, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item: FoodItem = foodList.get(position)

        holder.tvName.setText(item.getName())
        holder.tvDesc.setText(item.getDescription())
        holder.tvPrice.setText(String.format("RM %.2f", item.getPrice()))

        // "Add to Cart" logic (Placeholder for now)
        holder.btnAdd.setOnClickListener(View.OnClickListener { v: View? ->
            Toast.makeText(context, "Added " + item.getName() + " to Cart", Toast.LENGTH_SHORT)
                .show()
        })
    }

    override fun getItemCount(): Int {
        return foodList.size
    }

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var tvName: TextView
        var tvDesc: TextView
        var tvPrice: TextView
        var btnAdd: Button

        init {
            tvName = itemView.findViewById<TextView?>(R.id.tvFoodName)
            tvDesc = itemView.findViewById<TextView?>(R.id.tvFoodDesc)
            tvPrice = itemView.findViewById<TextView?>(R.id.tvFoodPrice)
            btnAdd = itemView.findViewById<Button?>(R.id.btnAddCart)
        }
    }
}