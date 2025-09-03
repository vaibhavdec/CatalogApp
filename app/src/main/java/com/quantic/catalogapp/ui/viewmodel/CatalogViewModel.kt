package com.quantic.catalogapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.quantic.catalogapp.data.model.CatalogContent
import com.quantic.catalogapp.data.model.Category
import com.quantic.catalogapp.data.model.repository.CatalogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch


@HiltViewModel
class CatalogViewModel @Inject constructor(
    private val repository: CatalogRepository
) : ViewModel() {


    private val uiStateForCatalogViewModel = MutableStateFlow(CatalogUiState())
    val uiStateForCatalogComposeScreen: StateFlow<CatalogUiState> = uiStateForCatalogViewModel

    // Root categories loaded from catalog.json (From Repository)
    private lateinit var rootCategories: List<Category>

    init {

        loadRootCategories()
    }

    private fun loadRootCategories() {
        viewModelScope.launch {
            uiStateForCatalogViewModel.update { it.copy(isLoading = true, error = null) }

            try {
                rootCategories = repository.loadCatalog()
                uiStateForCatalogViewModel.update {
                    it.copy(
                        isLoading = false,
                        currentList = rootCategories.map { c -> CatalogContent.Category(c) }
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                uiStateForCatalogViewModel.update {
                    it.copy(isLoading = false, error = e.message ?: "Unknown error")
                }
            }
        }
    }

    /**
     * Called when a category or item is clicked.
     * Updates the breadcrumb path and shows either subcategories or items.
     */
    fun onItemClicked(content: CatalogContent) {
        val newPath = uiStateForCatalogViewModel.value.pathStack.toMutableList().apply { add(content) }
        val newList = when (content) {
            is CatalogContent.Category ->
                content.category.subcategories?.map { CatalogContent.Category(it) }
                    ?: content.category.items?.map { CatalogContent.CategoryItem(it) }
                    ?: emptyList()

            is CatalogContent.CategoryItem ->
                content.item.items?.map { CatalogContent.CategoryItem(it) }.orEmpty()
        }
        uiStateForCatalogViewModel.update { it.copy(pathStack = newPath, currentList = newList) }
    }


    fun onBreadcrumbClick(index: Int) {
        if (index == -1) {
            // Reset to root
            uiStateForCatalogViewModel.update {
                it.copy(
                    pathStack = emptyList(),
                    currentList = rootCategories.map { c -> CatalogContent.Category(c) }
                )
            }
            return
        }

        val newPath = uiStateForCatalogViewModel.value.pathStack.take(index + 1)
        val last = newPath.lastOrNull()

        val newList = when (last) {
            is CatalogContent.Category -> {
                val subs =
                    last.category.subcategories?.map { CatalogContent.Category(it) }.orEmpty()
                val items = last.category.items?.map { CatalogContent.CategoryItem(it) }.orEmpty()
                subs + items
            }

            is CatalogContent.CategoryItem ->
                last.item.items?.map { CatalogContent.CategoryItem(it) }.orEmpty()

            else ->
                rootCategories.map { CatalogContent.Category(it) }
        }

        uiStateForCatalogViewModel.update { it.copy(pathStack = newPath, currentList = newList) }
    }


    //Condition to Checks if a category or item is a final
    fun isFinal(content: CatalogContent) = when (content) {
        is CatalogContent.Category ->
            content.category.subcategories.isNullOrEmpty() && content.category.items.isNullOrEmpty()

        is CatalogContent.CategoryItem ->
            content.item.items.isNullOrEmpty()
    }

     // Returns the price of a category item, if available.
    fun getPrice(content: CatalogContent): Int? =
        (content as? CatalogContent.CategoryItem)?.item?.price
}

/**
 * UI state for the catalog screen. *
 *  breadcrumb navigation (selected categories/items).
 * currentList Items to be displayed at the current navigation level.
 */
data class CatalogUiState(
    val pathStack: List<CatalogContent> = emptyList(),
    val currentList: List<CatalogContent> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

