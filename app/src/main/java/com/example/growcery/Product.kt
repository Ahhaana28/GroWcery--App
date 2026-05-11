package com.example.growcery

data class Product(
    val name: String,
    val price: Int,
    val image: Int,
    val category: String,
    var quantity: Int = 1
)