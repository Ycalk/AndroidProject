package com.example.androidproject.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import coil.compose.AsyncImage
import com.example.androidproject.viewmodel.MuseumViewModel
import androidx.compose.runtime.LaunchedEffect
import com.example.androidproject.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtworkDetailScreen(objectId: Int, viewModel: MuseumViewModel, onBackClick: () -> Unit) {
    val state by viewModel.detailState.collectAsState()
    val uriHandler = LocalUriHandler.current

    LaunchedEffect(objectId) {
        viewModel.loadArtworkDetail(objectId)
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (state) {
            is UiState.Loading -> CircularProgressIndicator()
            is UiState.Error -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Ошибка: ${(state as UiState.Error).message}",
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onBackClick) { Text("Назад") }
                }
            }
            is UiState.Success -> {
                val artwork = (state as UiState.Success).data
                val isFavorite by viewModel.isFavorite(artwork.objectID).collectAsState(initial = false)

                Column(modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)) {
                    TopAppBar(
                        title = {
                            Text(
                                text = artwork.department ?: "Неизвестный отдел",
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        navigationIcon = {
                            IconButton(onClick = onBackClick) {
                                Icon(
                                    Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Назад",
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        actions = {
                            IconButton(onClick = { viewModel.toggleFavorite(artwork, isFavorite) }) {
                                Icon(
                                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                                    contentDescription = "В избранное",
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        }
                    )

                    ConstraintLayout(
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    ) {
                        val (imageBox, titleText, artistText, cultureDateText, infoCard, webButton) = createRefs()

                        AsyncImage(
                            model = artwork.primaryImageSmall,
                            contentDescription = artwork.title ?: "Изображение",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .constrainAs(imageBox) {
                                    top.linkTo(parent.top)
                                    start.linkTo(parent.start)
                                    end.linkTo(parent.end)
                                }
                        )

                        Text(
                            text = artwork.title ?: "Без названия",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.constrainAs(titleText) {
                                top.linkTo(imageBox.bottom, margin = 24.dp)
                                start.linkTo(parent.start)
                                end.linkTo(parent.end)
                                width = Dimension.fillToConstraints
                            }
                        )

                        val artistName = artwork.artistDisplayName?.takeIf { it.isNotEmpty() } ?: "Неизвестный автор"
                        Text(
                            text = artistName,
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.constrainAs(artistText) {
                                top.linkTo(titleText.bottom, margin = 8.dp)
                                start.linkTo(parent.start)
                                end.linkTo(parent.end)
                            }
                        )

                        val culture = artwork.culture ?: ""
                        val date = artwork.objectDate ?: ""
                        val cultureDate = listOf(culture, date).filter { it.isNotEmpty() }.joinToString(", ")

                        Text(
                            text = cultureDate,
                            fontSize = 16.sp,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.constrainAs(cultureDateText) {
                                top.linkTo(artistText.bottom, margin = 4.dp)
                                start.linkTo(parent.start)
                                end.linkTo(parent.end)
                            }
                        )

                        OutlinedCard(
                            colors = CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
                            modifier = Modifier.constrainAs(infoCard) {
                                top.linkTo(cultureDateText.bottom, margin = 32.dp)
                                start.linkTo(parent.start)
                                end.linkTo(parent.end)
                                width = Dimension.fillToConstraints
                            }
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Text("ОПИСАНИЕ ОБЪЕКТА", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, letterSpacing = 1.sp)
                                Spacer(modifier = Modifier.height(12.dp))
                                ArtworkInfoRow("Техника", artwork.medium)
                                ArtworkInfoRow("Размеры", artwork.dimensions)

                                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = MaterialTheme.colorScheme.surfaceVariant)

                                Text("ПРОВЕНАНС", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, letterSpacing = 1.sp)
                                Spacer(modifier = Modifier.height(12.dp))
                                ArtworkInfoRow("Источник", artwork.creditLine)
                                ArtworkInfoRow("Хранилище", artwork.repository)
                                ArtworkInfoRow("Инв. номер", artwork.objectID.toString())
                            }
                        }

                        if (!artwork.objectURL.isNullOrEmpty()) {
                            OutlinedButton(
                                onClick = {
                                    uriHandler.openUri(artwork.objectURL)
                                },
                                modifier = Modifier.constrainAs(webButton) {
                                    top.linkTo(infoCard.bottom, margin = 24.dp)
                                    start.linkTo(parent.start)
                                    end.linkTo(parent.end)
                                    bottom.linkTo(parent.bottom, margin = 24.dp)
                                },
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary)
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Открыть", modifier = Modifier.padding(end = 8.dp))
                                Text("Посмотреть на сайте музея")
                            }
                        } else {
                            Spacer(modifier = Modifier.constrainAs(webButton) {
                                top.linkTo(infoCard.bottom, margin = 24.dp)
                                bottom.linkTo(parent.bottom, margin = 24.dp)
                            })
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ArtworkInfoRow(label: String, value: String?) {
    if (!value.isNullOrEmpty()) {
        Row(modifier = Modifier.padding(vertical = 6.dp)) {
            Text(
                text = label,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.width(100.dp)
            )
            Text(
                text = value,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
        }
    }
}