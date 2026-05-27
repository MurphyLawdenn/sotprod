package com.example.ssotproducts.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.ssotproducts.data.model.ProductEntity

@Database(entities = [ProductEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}
