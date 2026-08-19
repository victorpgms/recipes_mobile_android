package br.com.fiap.recipes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import br.com.fiap.recipes.ui.theme.RecipesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipesTheme {

            }
        }
    }
}

@Composable
fun InitialScream(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.LightGray)
    ){
        Image(
            painter = painterResource(R.drawable.cooking),
            contentDescription = "Ilustração de uma moça cozinhando",
            modifier = Modifier
                .align(alignment = Alignment.Center)
        )


    }
}

@Composable
@Preview
fun InitialScreamPreview(){
    RecipesTheme() {
        InitialScream()
    }
}
