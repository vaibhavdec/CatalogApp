package com.quantic.catalogapp.data.model

sealed class CatalogContent {
    data class Category(val category: com.quantic.catalogapp.data.model.Category) : CatalogContent()
    data class CategoryItem(val item: com.quantic.catalogapp.data.model.CategoryItem) : CatalogContent()
}