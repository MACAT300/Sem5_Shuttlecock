package com.example.orderingsystem.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.orderingsystem.R
import com.example.orderingsystem.models.Details
import com.example.orderingsystem.data.CartManager
import com.example.orderingsystem.models.CartDetails

class ProductAdapter(
    private var list: List<Details>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    // Update RecyclerView data after search/filter
    fun updateList(newList: List<Details>) {
        val diffResult = DiffUtil.calculateDiff(object : DiffUtil.Callback() { // contrast
            override fun getOldListSize() = list.size
            override fun getNewListSize() = newList.size
            override fun areItemsTheSame(oldPos: Int, newPos: Int) =     // id
                list[oldPos].id == newList[newPos].id
            override fun areContentsTheSame(oldPos: Int, newPos: Int) =  // price
                list[oldPos] == newList[newPos]
        })
        list = newList
        diffResult.dispatchUpdatesTo(this) // update list
    }
//    fun updateList(newList: List<Details>) {
//        list =    newList
//        notifyDataSetChanged()
//    }

    class ProductViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgProduct)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val desc: TextView = view.findViewById(R.id.tvDescription)
        val price: TextView = view.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val item = list[position]

        // Display product information
        holder.img.setImageResource(item.image)
        holder.title.text = item.name
        holder.desc.text = item.description
        holder.price.text = "RM %.2f".format(item.price)

        // Add product into shopping cart when clicked
        holder.itemView.setOnClickListener {
            CartManager.addItem(
                CartDetails(
                    product = item,
                    quantity = 1
                )
            )

            Toast.makeText(
                holder.itemView.context,
                "${item.name} added to cart",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // Total number of products
    override fun getItemCount(): Int = list.size
}