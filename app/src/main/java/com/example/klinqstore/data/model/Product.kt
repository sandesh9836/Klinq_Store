package com.example.klinqstore.data.model

data class Product(

    val id: String,

    val sku: String,

    val name: String,

    val price: String,

    val final_price: String,

    val brand_name: String,

    val description: String,

    val image: String,

    val images: List<String>,

    val configurable_option: List<ConfigurableOption>,

    val remaining_qty: Int,

    val review: Review
)