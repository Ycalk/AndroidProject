package com.example.androidproject.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.androidproject.data.MetObject
import com.example.androidproject.ui.navigation.Routes
import com.example.androidproject.viewmodel.MuseumViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(viewModel: MuseumViewModel, navController: NavController) {
    val favorites by viewModel.favorites.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Избранное", color = MaterialTheme.colorScheme.onPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.primary)
            )
        }
    ) { paddingValues ->
        if (favorites.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("Нет избранных элементов", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        } else {
            LazyColumn(modifier = Modifier.padding(paddingValues)) {
                items(favorites) { fav ->
                    val metObj = MetObject(
                        objectID = fav.objectID,
                        title = fav.title,
                        artistDisplayName = fav.artistDisplayName,
                        primaryImageSmall = fav.primaryImageSmall
                    )
                    ArtworkListItem(artwork = metObj, onClick = {
                        navController.navigate("${Routes.ARTWORK_DETAIL_BASE}/${fav.objectID}")
                    })
                }
            }
        }
    }
}