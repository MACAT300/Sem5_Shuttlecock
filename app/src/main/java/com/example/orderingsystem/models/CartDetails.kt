package com.example.orderingsystem.models

data class CartDetails (
    val product: Details,
    var quantity: Int = 1
)