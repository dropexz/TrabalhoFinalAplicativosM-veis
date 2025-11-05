package com.example.moviecatalog.data.remote

import com.example.moviecatalog.data.model.MovieListResponse
import retrofit2.http.GET

interface MovieApiService {

    @GET("movie/popular")
    suspend fun getPopularMovies(): MovieListResponse
}
