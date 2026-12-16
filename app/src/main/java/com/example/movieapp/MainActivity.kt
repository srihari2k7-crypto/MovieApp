package com.example.movieapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.movieapp.ui.theme.MovieAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MovieAppTheme {
                val viewModelO = remember {MovieViewModel()}
                DrawUi(viewModelO)
            }
        }
    }
}
@Composable
fun DrawUi(vmo : MovieViewModel)
{
    val pmovies by vmo.pmovies.collectAsState()
    val umovies by vmo.umovies.collectAsState()



    //drawstate
    Box(modifier = Modifier
        .fillMaxSize()
        .background(color = Color.Black)
        .padding(16.dp))
    {
        Column {
            Text(text = "Movie App", color = Color.White, textDecoration = TextDecoration.Underline)
            Spacer(modifier = Modifier.height(16.dp))
            if (pmovies.isEmpty())
            {
                Text(text = " Popular Movies Loading.....",
                    color = Color.White,
                )

            }
            else
            {
                LazyRow {
                    items(pmovies)
                    {
                            movie -> Text(text = movie.title,
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 8.dp))
                    }
                }
            }
            if (umovies.isEmpty())
            {
                Text(text = " Upcoming Movies Loading.....",
                    color = Color.White,
                )

            }
            else
            {
                LazyRow {
                    items(umovies)
                    {
                            movie -> Text(text = movie.title,
                        color = Color.White,
                        modifier = Modifier.padding(vertical = 8.dp))
                    }
                }
            }
        }
    }
}
