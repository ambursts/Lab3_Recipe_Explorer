package com.example.recipeexplorer
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
//storing and changing here
class RecipeViewModel : ViewModel() {

    //included per instructions but searched syntax for proper formatting
    private val _uiState = MutableStateFlow(Recipe(0, "",""))

    val uiState: StateFlow<Recipe> = _uiState.asStateFlow()

    fun setRecipe(recipe: Recipe) {
        _uiState.value = recipe
    }
}