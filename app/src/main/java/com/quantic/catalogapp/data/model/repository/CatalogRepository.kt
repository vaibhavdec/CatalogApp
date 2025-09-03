package com.quantic.catalogapp.data.model.repository


import android.content.Context
import com.quantic.catalogapp.data.model.Category
import com.quantic.catalogapp.utils.loadCatalogFromAsset
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject

class CatalogRepository @Inject constructor (@ApplicationContext private val context: Context) {

    suspend fun loadCatalog(): List<Category> {
        // Load JSON from assets and return as List<Category>
        return loadCatalogFromAsset(context)
    }
}
