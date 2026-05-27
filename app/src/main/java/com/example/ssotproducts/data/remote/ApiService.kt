package com.example.ssotproducts.data.remote

import com.example.ssotproducts.data.model.CategoryDto
import com.example.ssotproducts.data.model.ProductDto
import retrofit2.http.GET

interface ApiService {
    @GET("products")
    suspend fun getProducts(): List<ProductDto>

    @GET("categories")
    suspend fun getCategories(): List<CategoryDto>
}
