package com.example.littlelemon

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.example.littlelemon.ui.theme.LittleLemonTheme
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

class MainActivity : ComponentActivity() {
    private val httpClient = HttpClient(Android) {
        install(ContentNegotiation) {
            val json = Json { ignoreUnknownKeys = true }
            json(json)
            json(json, contentType = ContentType.Text.Plain)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        fetchAndStoreMenu()
        setContent {
            LittleLemonTheme {
                val navController = rememberNavController()
                MyNavigation(navController = navController)
            }
        }
    }

    private fun fetchAndStoreMenu() {
        val menuItemDao = MenuDatabase.getInstance(applicationContext).menuItemDao()
        lifecycleScope.launch(Dispatchers.IO) {
            runCatching {
                httpClient
                    .get("https://raw.githubusercontent.com/Meta-Mobile-Developer-PC/Working-With-Data-API/main/menu.json")
                    .body<MenuNetwork>()
            }.onSuccess { menuNetwork ->
                menuItemDao.insertAll(
                    menuNetwork.menu.map { menuItem ->
                        MenuItemRoom(
                            id = menuItem.id,
                            title = menuItem.title,
                            description = menuItem.description,
                            price = menuItem.price,
                            image = menuItem.image,
                            category = menuItem.category
                        )
                    }
                )
            }.onFailure { error ->
                Log.e("LittleLemon", "Unable to refresh menu", error)
            }
        }
    }

    override fun onDestroy() {
        httpClient.close()
        super.onDestroy()
    }
}
