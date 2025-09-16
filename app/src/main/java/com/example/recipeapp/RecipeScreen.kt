package com.example.recipeapp

import Category
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter

@Composable
fun RecipeScreen(modifier: Modifier = Modifier){
    val viewModel: MainViewModel = viewModel()
    val viewState by viewModel.categoriesState
    Box(modifier = Modifier.fillMaxSize()) {
        when {
            viewState.isLoading -> {
                CircularProgressIndicator(
                    modifier = modifier.align(Alignment.Center),
                )
            }

            viewState.error != null ->{
                Text("Error occurred..")
            }

            else ->{
                //display categories
                CategoryScreen(viewState.list)
            }
        }
    }
}

@Composable
fun CategoryScreen(categories:List<Category>){
    LazyVerticalGrid(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        columns = GridCells.Fixed(2)
    ) {
        items(categories){
            category ->
                CategoryItem(category)
        }
    }
}

//how each item in the grid looks
@Composable
fun CategoryItem(category: Category){
    Column(
        modifier= Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = rememberAsyncImagePainter(category.strCategoryThumb),
            contentDescription = "Category image",
            modifier = Modifier.fillMaxSize().aspectRatio(1f)
        )
        Text(
            text = category.strCategory,
            color = Color.Black,
            style = TextStyle(fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(top=4.dp, bottom = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeScreenPreview(){
    RecipeScreen()
}