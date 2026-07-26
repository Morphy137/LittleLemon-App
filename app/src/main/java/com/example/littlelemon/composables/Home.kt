package com.example.littlelemon.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.livedata.observeAsState
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.littlelemon.MenuDatabase
import com.example.littlelemon.MenuItemRoom
import com.example.littlelemon.ProfileDestination
import com.example.littlelemon.R
import com.example.littlelemon.ui.theme.LittleLemonTheme

private val LittleLemonGreen = Color(0xFF495E57)
private val LittleLemonYellow = Color(0xFFF4CE14)
private val HomeText = Color(0xFF1C1B1F)

@Composable
fun Home(navController: NavHostController, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val menuItems by remember(context) {
        MenuDatabase.getInstance(context).menuItemDao().observeAll()
    }.observeAsState(emptyList())
    var searchPhrase by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    val categories = menuItems.map { it.category }.distinct()
    val filteredMenuItems = menuItems.filter { menuItem ->
        val matchesSearch = searchPhrase.isBlank() ||
            menuItem.title.contains(searchPhrase.trim(), ignoreCase = true)
        val matchesCategory = selectedCategory == null ||
            menuItem.category.equals(selectedCategory, ignoreCase = true)
        matchesSearch && matchesCategory
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .verticalScroll(rememberScrollState())
    ) {
        HomeHeader(
            onProfileClick = { navController.navigate(ProfileDestination.route) },
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        HeroSection(
            searchPhrase = searchPhrase,
            onSearchPhraseChange = { searchPhrase = it }
        )
        Text(
            text = "Order for delivery!",
            color = HomeText,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 24.dp, top = 28.dp, end = 24.dp, bottom = 8.dp)
        )
        if (menuItems.isEmpty()) {
            CircularProgressIndicator(
                color = LittleLemonGreen,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(32.dp)
            )
        } else {
            MenuBreakdown(
                categories = categories,
                selectedCategory = selectedCategory,
                onCategorySelected = { selectedCategory = it }
            )
            if (filteredMenuItems.isEmpty()) {
                Text(
                    text = "No menu items found.",
                    color = HomeText,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(24.dp)
                )
            } else {
                MenuItems(
                    menuItems = filteredMenuItems,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }
        }
    }
}

@Composable
private fun HomeHeader(onProfileClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Little Lemon logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(0.65f)
                .height(56.dp)
        )

        IconButton(
            onClick = onProfileClick,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(48.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.profile),
                contentDescription = "Open profile",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(50))
            )
        }
    }
}

@Composable
private fun HeroSection(
    searchPhrase: String,
    onSearchPhraseChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(LittleLemonGreen)
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        Text(
            text = "Little Lemon",
            color = LittleLemonYellow,
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Chicago",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "We are a family-owned Mediterranean restaurant, focused on traditional recipes served with a modern twist.",
                color = Color.White,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
            Image(
                painter = painterResource(R.drawable.hero_image),
                contentDescription = "Little Lemon restaurant food",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 120.dp, height = 132.dp)
                    .clip(RoundedCornerShape(12.dp))
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        TextField(
            value = searchPhrase,
            onValueChange = onSearchPhraseChange,
            placeholder = { Text("Enter search phrase") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedTextColor = HomeText,
                unfocusedTextColor = HomeText,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedPlaceholderColor = Color(0xFF6B6B6B),
                unfocusedPlaceholderColor = Color(0xFF6B6B6B),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun MenuBreakdown(
    categories: List<String>,
    selectedCategory: String?,
    onCategorySelected: (String?) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        (listOf<String?>(null) + categories).forEach { category ->
            val selected = category == selectedCategory
            Button(
                onClick = { onCategorySelected(category) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selected) LittleLemonGreen else Color(0xFFEDEFEE),
                    contentColor = if (selected) Color.White else LittleLemonGreen
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    text = category?.replaceFirstChar { it.titlecase() } ?: "All",
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun MenuItems(menuItems: List<MenuItemRoom>, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        menuItems.forEach { menuItem ->
            MenuItem(menuItem)
            HorizontalDivider(color = Color(0xFFE0E0E0))
        }
    }
}

@Composable
@OptIn(ExperimentalGlideComposeApi::class)
private fun MenuItem(menuItem: MenuItemRoom) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = menuItem.title,
                color = HomeText,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = menuItem.description,
                color = LittleLemonGreen,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$${menuItem.price}",
                color = LittleLemonGreen,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        GlideImage(
            model = when (menuItem.id) {
                2 -> R.drawable.lemon_dessert
                3 -> R.drawable.grilled_fish
                else -> menuItem.image
            },
            contentDescription = menuItem.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(96.dp)
                .clip(RoundedCornerShape(8.dp))
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
private fun HomePreview() {
    LittleLemonTheme(dynamicColor = false) {
        Home(navController = rememberNavController())
    }
}
