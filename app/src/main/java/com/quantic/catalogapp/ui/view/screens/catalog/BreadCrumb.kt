package com.quantic.catalogapp.ui.view.screens.catalog


import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quantic.catalogapp.data.model.CatalogContent

@Composable
fun BreadcrumbComponent(
    path: List<CatalogContent>,
    onCrumbClick: (Int) -> Unit
) {
    Row(
        modifier = Modifier.padding(8.dp)
    ) {
        // Home crumb
        val isAtRoot = path.isEmpty()
        BreadcrumbItem(
            label = "Home",
            onClick = { onCrumbClick(-1) },
            leadingIcon = { Icon(Icons.Default.Home, contentDescription = "Home") },
            isActive = isAtRoot
        )

        // Path crumbs
        path.forEachIndexed { index, content ->
            val name = when (content) {
                is CatalogContent.Category -> content.category.name
                is CatalogContent.CategoryItem -> content.item.name
            }

            BreadcrumbSeparator()

            BreadcrumbItem(
                label = name,
                onClick = { onCrumbClick(index) },
                isActive = index == path.lastIndex
            )
        }
    }
}

@Composable
private fun BreadcrumbItem(
    label: String,
    onClick: () -> Unit,
    leadingIcon: (@Composable () -> Unit)? = null,
    isActive: Boolean = false
) {
    val containerColor: Color
    val contentColor: Color

//    if (isActive) {
        containerColor = MaterialTheme.colorScheme.secondaryContainer
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
//    } else {
//        containerColor = MaterialTheme.colorScheme.primaryContainer
//        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
//    }

    val clickable = if (isActive) null else onClick

    Surface(
        onClick = { clickable?.invoke() },
        enabled = clickable != null,
        shape = MaterialTheme.shapes.small,
        color = containerColor,
        tonalElevation = if (isActive) 4.dp else 2.dp,
        modifier = Modifier.wrapContentHeight()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
        ) {
            leadingIcon?.invoke()
            if (leadingIcon != null) {
                Text(text = " ")
            }
            Text(
                text = label,
                fontSize = 12.sp,
                color = contentColor
            )
        }
    }
}

@Composable
private fun BreadcrumbSeparator() {
    Text(
        text = ">",
        fontSize = 14.sp,
        modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp),
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
