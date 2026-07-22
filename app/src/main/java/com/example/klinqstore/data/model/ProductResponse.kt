package com.example.klinqstore.data.model

data class ProductResponse(
    val status: Int,
    val message: String,
    val data: Product
)