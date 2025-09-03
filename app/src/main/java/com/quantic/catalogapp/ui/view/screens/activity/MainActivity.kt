package com.quantic.catalogapp.ui.view.screens.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.quantic.catalogapp.ui.theme.MyApplicationTheme
import com.quantic.catalogapp.ui.view.screens.catalog.CatalogScreen
import com.quantic.catalogapp.ui.viewmodel.CatalogViewModel
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val viewModel: CatalogViewModel = viewModel()
                CatalogScreen(viewModel)
            }
        }
    }
}

