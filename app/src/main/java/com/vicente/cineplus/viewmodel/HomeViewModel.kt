package com.vicente.cineplus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class Movie(
    val id: Int,
    val title: String,
    val poster: String,
    val isFavorite: Boolean = false
)

class HomeViewModel : ViewModel() {
    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies

    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading

    init {
        loadMovies()
    }

    private fun loadMovies() {
        viewModelScope.launch {
            _isLoading.value = true
            _movies.value = listOf(
                Movie(1, "Spider-Man", "https://image.tmdb.org/t/p/w500/1g0dhYtq4irTY1kKKK0EmMlH0g4.jpg", false),
                Movie(2, "Avengers", "https://image.tmdb.org/t/p/w500/7WsyChQLEftFiDOVTGkv3hFpyyt.jpg", false),
                Movie(3, "Inception", "https://image.tmdb.org/t/p/w500/9gk7adHYeDkX2aqR4e3aqfU7FE8.jpg", false)
            )
            _isLoading.value = false
        }
    }

    fun toggleFavorite(movieId: Int) {
        _movies.value = _movies.value.map { movie ->
            if (movie.id == movieId) movie.copy(isFavorite = !movie.isFavorite) else movie
        }
    }
}