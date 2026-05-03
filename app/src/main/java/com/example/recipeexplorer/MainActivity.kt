package com.example.recipeexplorer
//add imports as needed (alt +ent feature)
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipeexplorer.ui.theme.RecipeExplorerTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeExplorerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    val viewModel: RecipeViewModel = viewModel()
                    val windowSize = calculateWindowSizeClass(this)
                    val changeToDetails: (Recipe) -> Unit = { recipe: Recipe ->
                        viewModel.setRecipe(recipe)

                        if (windowSize.widthSizeClass == WindowWidthSizeClass.Compact) {
                            navController.navigate("RecipeDetails/${recipe.id}")
                        }
                    }

                    //navigation feature applied here for listing, and holding recipe info
                    NavHost(
                        navController = navController,

                        startDestination = "RecipeList",
                        modifier = Modifier.padding(innerPadding)
                    )
                    {

                        composable(route="RecipeList"){
                            RecipeExplorerApp(viewModel, windowSize, changeToDetails)
                        }
                        composable(
                            //had to pass ID arguments per instructions (searched to get syntax right)
                            route = "RecipeDetails/{recipeId}",
                            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
                        )
                        {
                            RecipeDetailScreen(viewModel, modifier = Modifier)
                        }
                    }
                }
            }
        }
    }
}
//had to search the implementation of Nav and ViewModel
//Alt + Ent to figure out where the problem was the searched it