package com.example.moviecatalog.data.repository

import android.content.Context
import com.example.moviecatalog.data.local.AppDatabase
import com.example.moviecatalog.data.local.FavoriteMovie
import com.example.moviecatalog.data.model.MovieListResponse
import com.example.moviecatalog.data.remote.RetrofitInstance

class MovieRepository(context: Context) {

    private val apiService = RetrofitInstance.api
    private val favoriteDao = AppDatabase.getDatabase(context).favoriteDao()

    // ---- API ----
    suspend fun getPopularMovies(): MovieListResponse {
        return apiService.getPopularMovies()
    }

    // ---- ROOM ----
    suspend fun getFavorites(): List<FavoriteMovie> = favoriteDao.getAllFavorites()

    suspend fun addFavorite(movie: FavoriteMovie) = favoriteDao.addFavorite(movie)

    suspend fun removeFavorite(movie: FavoriteMovie) = favoriteDao.removeFavorite(movie)

    suspend fun isFavorite(id: Int): Boolean = favoriteDao.getFavoriteById(id) != null
}
