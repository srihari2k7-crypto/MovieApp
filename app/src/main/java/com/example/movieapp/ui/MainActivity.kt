package com.example.movieapp.ui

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.movieapp.data.model.Movie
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
            Text(text = "Popular Movies")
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
                    items(pmovies){
                        movie -> DrawMovie(movie)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Upcoming movies")
            if (umovies.isEmpty())
            {
                Text(text = " Upcoming Movies Loading.....",
                    color = Color.White,
                )

            }
            else
            {
                LazyRow {
                    items(umovies){
                            movie -> DrawMovie(movie)
                    }
                }
            }
        }
    }
}
@Composable
fun DrawMovie(movie: Movie)
{
    Column(
        modifier = Modifier
            .width(130.dp)
            .padding(4.dp)
    ){
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500/${movie.posterPath}",
            contentDescription = movie.title,
            modifier = Modifier
                .width(130.dp)
                .height(190.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = movie.title,
            color = Color.White,
            fontSize = 12.sp,
            maxLines = 1

        )
    }
}
