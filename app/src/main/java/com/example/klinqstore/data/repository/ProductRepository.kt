package com.example.klinqstore.data.repository

import com.example.klinqstore.data.api.RetrofitClient

class ProductRepository {

    suspend fun getProduct() =
        RetrofitClient.api.getProduct()

}