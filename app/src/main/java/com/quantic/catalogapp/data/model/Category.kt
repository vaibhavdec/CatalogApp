package com.quantic.catalogapp.data.model

data class RootData(
    val categories: List<Category>
)

data class Category(
    val id: Int,
    val name: String,
    val subcategories: List<Category>?,
    val items: List<CategoryItem>?
)

data class CategoryItem(
    val id: Int,
    val name: String,
    val price: Int? = null,
    val items: List<CategoryItem>? = null
)
