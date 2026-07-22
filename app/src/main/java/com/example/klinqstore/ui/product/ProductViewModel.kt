package com.example.klinqstore.ui.product

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.klinqstore.data.model.ProductResponse
import com.example.klinqstore.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    val productLiveData = MutableLiveData<ProductResponse>()

    val loading = MutableLiveData<Boolean>()

    fun loadProduct() {

        loading.value = true

        viewModelScope.launch {

            try {

                val response = repository.getProduct()

                productLiveData.postValue(response)

            } finally {

                loading.postValue(false)

            }

        }

    }

}