package com.example.orderingsystem.data

import com.example.orderingsystem.models.CartDetails

object CartManager {

    val cartList = mutableListOf<CartDetails>()

    fun addItem(item: CartDetails) {
        val existing = cartList.find { it.product.id == item.product.id }

        if (existing != null) {
            existing.quantity += item.quantity
        } else {
            cartList.add(item)
        }
    }

    fun removeItem(item: CartDetails) {
        cartList.remove(item)
    }

    fun clear() {
        cartList.clear()
    }
}