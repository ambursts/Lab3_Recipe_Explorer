package com.example.recipeexplorer

//added imports as needed
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
@Composable
fun RecipeExplorerApp(
    viewModel: RecipeViewModel,
    windowSize: WindowSizeClass,
    changeToDetails: (Recipe) -> Unit
)
{
    //changes the layout passed on size aka >600dp per instructions
    if (windowSize.widthSizeClass == WindowWidthSizeClass.Compact) {
        Column {

            RecipeListScreen(changeToDetails, modifier = Modifier.fillMaxSize())
        }
    }

    else
    {
        Row(modifier = Modifier.fillMaxSize()) {
            RecipeDetailScreen(viewModel, modifier = Modifier.weight(1f))
            RecipeListScreen(changeToDetails, modifier = Modifier.weight(1f))

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
//per the instructions but did search proper syntax for error issue
@Composable
fun RecipeListScreen(
    changeToDetails: (Recipe) -> Unit,
    modifier: Modifier = Modifier
)
{
    //listing all the examples given in the sample pictures
    val recipeList = listOf(
        Recipe(1, "Spaghetti Bolognese", "A classic Italian dish with rich meat sauce."),
        Recipe(2, "Chicken Curry", "A spicy and savory curry with tender chicken pieces."),
        Recipe(3, "Beef Stroganoff", "A creamy dish with sautéed pieces of beef and mushrooms")
    )
    //makes the title stand out
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text( text = "Recipe List",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        },
        modifier = modifier

    )
    { paddingValues ->
        LazyColumn  (
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(recipeList) { recipe ->
                RecipeItem(recipe, changeToDetails)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    viewModel: RecipeViewModel,
    modifier: Modifier = Modifier
)
{
    val data = viewModel.uiState.collectAsStateWithLifecycle()
    val recipe = data.value

    //matched syntax to instructions but had to search Scaffold (i didn't remember the parenthesis)
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val displayTitle = recipe.name.ifEmpty {
                        "Recipe Explorer"
                    }

                    Text(text = displayTitle)
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        )
        {
            if (recipe.name.isEmpty()) {
                Text(text = "Please select a recipe.")
            }
            else
            {
                Text(text = recipe.description)
            }
        }
    }
}
@Composable
fun RecipeItem(recipe: Recipe, changeToDetails: (Recipe) -> Unit) {
    //basic user interaction feature
    Card(onClick = {
        changeToDetails(recipe)
    }

    )

    {
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        {
            //displaying order
            Text(text = recipe.name, fontWeight = FontWeight.Bold)
            Text(text = recipe.description)

        }
    }
}