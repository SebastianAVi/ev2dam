package com.vicente.cineplus.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.vicente.cineplus.viewmodel.HomeViewModel

@Composable
fun HomeScreen(navController: NavController, viewModel: HomeViewModel) {
    val favoritos by viewModel.favoritos.collectAsState()
    var loading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(1000)
        loading = false
    }

    AnimatedVisibility(visible = !loading) {
        LazyColumn {
            items(mockPeliculas.size) { i ->
                val peli = mockPeliculas[i]
                Card(modifier = Modifier.padding(8.dp)) {
                    Row {
                        AsyncImage(
                            model = peli.imagen,
                            contentDescription = null,
                            modifier = Modifier.size(80.dp)
                        )
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(peli.titulo, style = MaterialTheme.typography.titleMedium)
                            Text(peli.genero)
                            Button(onClick = { viewModel.addFavorito(peli) }) {
                                Text("Favorito")
                            }
                        }
                    }
                }
            }
        }
    }
}

val mockPeliculas = listOf(
    Pelicula(1, "Dune 2", "Ciencia Ficción", "https://image.tmdb.org/t/p/w200/8cdWjvZQUExUUTzyp4t6EDMUBj4.jpg"),
    Pelicula(2, "Oppenheimer", "Drama", "https://image.tmdb.org/t/p/w200/8Gxv8gSFCU0XGDykEGv7zR1n2ua.jpg")
)

data class Pelicula(val id: Int, val titulo: String, val genero: String, val imagen: String)