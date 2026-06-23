package com.example.orderingsystem.models

data class Details (
    val id : Int,
    val name : String,
    val description : String,
    val price : Double,
    val image : Int,
    val category: String,
    var quantity : Int = 0
)
