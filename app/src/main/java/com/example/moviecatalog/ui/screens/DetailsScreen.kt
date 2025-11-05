package com.example.moviecatalog.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.moviecatalog.data.local.FavoriteMovie
import com.example.moviecatalog.data.repository.MovieRepository
import kotlinx.coroutines.launch

@Composable
fun DetailsScreen(movieId: Int) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val repository = remember { MovieRepository(context) }
    val coroutineScope = rememberCoroutineScope()

    var movie by remember { mutableStateOf<com.example.moviecatalog.data.model.MovieResponse?>(null) }
    var isFavorite by remember { mutableStateOf(false) }

    LaunchedEffect(movieId) {
        try {
            val movieDetails = repository.getPopularMovies().results.find { it.id == movieId }
            movie = movieDetails
            isFavorite = repository.isFavorite(movieId)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    movie?.let { m ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${m.posterPath}",
                contentDescription = m.title,
                modifier = Modifier
                    .height(300.dp)
                    .fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = m.title, style = MaterialTheme.typography.h5, fontWeight = FontWeight.Bold)
            Text(text = "⭐ ${m.voteAverage ?: "-"}")
            Text(text = "Lançamento: ${m.releaseDate ?: "-"}", style = MaterialTheme.typography.body2)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = m.overview ?: "Sem descrição disponível.")

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    coroutineScope.launch {
                        if (isFavorite) {
                            repository.removeFavorite(
                                FavoriteMovie(
                                    id = m.id,
                                    title = m.title,
                                    posterPath = m.posterPath,
                                    voteAverage = m.voteAverage,
                                    releaseDate = m.releaseDate
                                )
                            )
                        } else {
                            repository.addFavorite(
                                FavoriteMovie(
                                    id = m.id,
                                    title = m.title,
                                    posterPath = m.posterPath,
                                    voteAverage = m.voteAverage,
                                    releaseDate = m.releaseDate
                                )
                            )
                        }
                        isFavorite = !isFavorite
                    }
                }
            ) {
                Text(if (isFavorite) "💔 Remover dos Favoritos" else "❤️ Adicionar aos Favoritos")
            }
        }
    } ?: run {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}
