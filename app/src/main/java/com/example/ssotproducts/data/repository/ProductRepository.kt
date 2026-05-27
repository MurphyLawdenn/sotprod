package com.example.ssotproducts.data.repository

import com.example.ssotproducts.data.local.ProductDao
import com.example.ssotproducts.data.remote.ApiService
import com.example.ssotproducts.data.model.CategoryDto
import com.example.ssotproducts.data.model.ProductDto
import com.example.ssotproducts.data.model.ProductEntity
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val api: ApiService,
    private val dao: ProductDao
) {
    fun getProducts(): Flow<List<ProductEntity>> = dao.getAll()

    private suspend fun fetchDataConcurrently(): Pair<List<ProductDto>, List<CategoryDto>> =
        coroutineScope {
            val productsDeferred = async { api.getProducts() }
            val categoriesDeferred = async { api.getCategories() }
            val products = productsDeferred.await()
            val categories = categoriesDeferred.await()
            products to categories
        }

    suspend fun refreshProducts() {
        val (products, categories) = fetchDataConcurrently()
        val entities = products.map { dto ->
            ProductEntity(
                id = dto.id,
                name = dto.name,
                category = categories.find { it.id == dto.categoryId }?.name ?: "Unknown",
                price = dto.price
            )
        }
        dao.insertAll(entities)
    }
}
