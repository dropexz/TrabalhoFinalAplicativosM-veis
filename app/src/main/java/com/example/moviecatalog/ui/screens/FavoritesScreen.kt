package com.example.moviecatalog.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.moviecatalog.data.local.FavoriteMovie
import com.example.moviecatalog.ui.viewmodel.FavoritesViewModel

@Composable
fun FavoritesScreen(
    onMovieClick: (Int) -> Unit,
    viewModel: FavoritesViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
    val favorites by viewModel.favorites.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("⭐ Meus Favoritos") }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            if (favorites.isEmpty()) {
                Text(
                    text = "Nenhum favorito salvo ainda 💔",
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(8.dp)
                ) {
                    items(favorites) { movie ->
                        FavoriteItem(movie = movie, onClick = { onMovieClick(movie.id) }) {
                            viewModel.removeFavorite(movie)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FavoriteItem(movie: FavoriteMovie, onClick: () -> Unit, onRemove: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp)
            .clickable(onClick = onClick),
        elevation = 4.dp
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${movie.posterPath}",
                contentDescription = movie.title,
                modifier = Modifier
                    .width(100.dp)
                    .height(150.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.align(Alignment.CenterVertically)) {
                Text(text = movie.title, style = MaterialTheme.typography.h6)
                Text(text = "⭐ ${movie.voteAverage ?: "-"}", style = MaterialTheme.typography.body2)
                Text(text = movie.releaseDate ?: "", style = MaterialTheme.typography.caption)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onRemove) {
                    Text("Remover")
                }
            }
        }
    }
}
