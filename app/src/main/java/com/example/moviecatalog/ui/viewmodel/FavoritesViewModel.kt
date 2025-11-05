package com.example.moviecatalog.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviecatalog.data.local.FavoriteMovie
import com.example.moviecatalog.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FavoritesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = MovieRepository(application.applicationContext)

    private val _favorites = MutableStateFlow<List<FavoriteMovie>>(emptyList())
    val favorites: StateFlow<List<FavoriteMovie>> = _favorites

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        viewModelScope.launch {
            _favorites.value = repository.getFavorites()
        }
    }

    fun removeFavorite(movie: FavoriteMovie) {
        viewModelScope.launch {
            repository.removeFavorite(movie)
            loadFavorites()
        }
    }
}
