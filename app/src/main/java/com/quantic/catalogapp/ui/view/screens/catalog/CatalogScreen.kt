package com.quantic.catalogapp.ui.view.screens.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.quantic.catalogapp.data.model.CatalogContent
import com.quantic.catalogapp.ui.viewmodel.CatalogViewModel

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun CatalogScreen(viewModel: CatalogViewModel = hiltViewModel()) {

    val uiState by viewModel.uiStateForCatalogComposeScreen.collectAsState()

    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            title = {
                Text("Catalog App")
            }, colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = MaterialTheme.colorScheme.primary,   // background color
                titleContentColor = MaterialTheme.colorScheme.onPrimary // text color
            )
        )
    }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            BreadcrumbComponent(
                path = uiState.pathStack,
                onCrumbClick = viewModel::onBreadcrumbClick
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.currentList) { content ->
                    val isFinal = viewModel.isFinal(content)
                    val price = viewModel.getPrice(content)

                    CatalogCard(
                        name = when (content) {
                            is CatalogContent.Category -> content.category.name
                            is CatalogContent.CategoryItem -> content.item.name
                        },
                        isFinal = isFinal,
                        price = price,
                        onClick = {
                            if (!isFinal) viewModel.onItemClicked(content)
                        }
                    )
                }
            }
        }

    }

}

@Composable
fun CatalogCard(
    name: String,
    isFinal: Boolean,
    price: Int?,
    onClick: () -> Unit
) {
    val backgroundColor = if (isFinal) Color(0xFFFFD770) else Color(0xFF81C766)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Price bar box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.DarkGray)
                    .padding(vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = price?.let { "₹$it" } ?: " ",
                    color = Color.White,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Name
            Text(
                text = name,
                color = Color.Black,
                fontSize = 12.sp,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CatalogScreenPreview() {
   // CatalogScreen()
}

