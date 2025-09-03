package com.quantic.catalogapp.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.quantic.catalogapp.data.model.Category
import com.quantic.catalogapp.data.model.RootData
import java.io.IOException


//Read json from local assets folder
fun loadCatalogFromAsset(context: Context, fileName: String = "catalog.json"): List<Category> {
    return try {
        context.assets.open(fileName).bufferedReader().use { reader ->
            val jsonString = reader.readText()
            Gson().fromJson(jsonString, RootData::class.java)?.categories.orEmpty()
        }
    } catch (e: IOException) {
        e.printStackTrace()
        emptyList()
    } catch (e: JsonSyntaxException) {
        e.printStackTrace()
        emptyList()
    }
}
