package com.example.orderingsystem.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.orderingsystem.R
import com.example.orderingsystem.data.CartManager
import com.example.orderingsystem.models.CartDetails

class OrderAdapter(
    private val list: MutableList<CartDetails>,
    private val onChange: () -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    class OrderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgProduct)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val qty: TextView = view.findViewById(R.id.quantity_item)
        val delete: ImageButton = view.findViewById(R.id.delete_button)

        val plus: ImageButton = view.findViewById(R.id.btnPlus)
        val minus: ImageButton = view.findViewById(R.id.btnMinus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.order_item, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {

        val item = list[position]

        holder.img.setImageResource(item.product.image)
        holder.title.text = item.product.name
        holder.price.text = "RM %.2f".format(item.product.price)
        holder.qty.text = item.quantity.toString()

        // Increase quantity
        holder.plus.setOnClickListener {
            val item = list.getOrNull(holder.adapterPosition) ?: return@setOnClickListener
            item.quantity++
            notifyItemChanged(holder.adapterPosition)
            onChange()
        }

        // Decrease quantity
        holder.minus.setOnClickListener {
            val item = list.getOrNull(holder.adapterPosition) ?: return@setOnClickListener
            if (item.quantity > 1) {
                item.quantity--
                notifyItemChanged(holder.adapterPosition)
                onChange()
            }
        }

        // Remove item from cart
        holder.delete.setOnClickListener {
            val currentPosition = holder.adapterPosition
            if (currentPosition == RecyclerView.NO_ID.toInt() || currentPosition < 0 || currentPosition >= list.size) return@setOnClickListener

            val currentItem = list[currentPosition]
            list.removeAt(currentPosition)
            CartManager.removeItem(currentItem)
            notifyItemRemoved(currentPosition)
            onChange()
        }
    }

    // Total number of cart items
    override fun getItemCount(): Int = list.size
}