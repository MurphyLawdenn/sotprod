package com.example.ssotproducts.data.model

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProductDto(
    val id: Int,
    val name: String,
    val categoryId: Int,
    val price: Double
)

@JsonClass(generateAdapter = true)
data class CategoryDto(
    val id: Int,
    val name: String
)
