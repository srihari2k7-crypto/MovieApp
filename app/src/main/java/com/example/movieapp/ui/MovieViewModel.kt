package com.example.movieapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.data.model.Movie
import com.example.movieapp.data.repository.MovieRepo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {
    private val repo = MovieRepo()
    init {
        loadPopularMovies()
        loadUpcomingMovies()
    }

    private var _pmovies = MutableStateFlow<List<Movie>> (emptyList())
    val pmovies : StateFlow<List<Movie>> = _pmovies
    private var _umovies = MutableStateFlow<List<Movie>> (emptyList())
    val umovies : StateFlow<List<Movie>> = _umovies

    fun loadPopularMovies()
    {
        viewModelScope.launch{
            try
            {
                var response = repo.fetchPopularMovie()
                println("DEBUG : SUCCESS _ Fetched ${_pmovies.value.size}")
                _pmovies.value = response.results
            }
            catch (e : Exception)
            {
                println("DEBUG : Failure _ Fetched 0")
                e.printStackTrace()
            }
        }
    }
    fun loadUpcomingMovies()
    {
        viewModelScope.launch{
            try
            {
                var response = repo.fetchUpcomingMovie()
                println("DEBUG : SUCCESS _ Fetched ${_umovies.value.size}")

                _umovies.value = response.results
            }
            catch (e : Exception)
            {
                println("DEBUG : Failure _ Fetched 0")
                e.printStackTrace()
            }
        }
    }

}
