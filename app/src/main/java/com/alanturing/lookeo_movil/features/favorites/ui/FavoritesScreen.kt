package com.alanturing.lookeo_movil.features.favorites.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.alanturing.lookeo_movil.core.ui.icons.favorite
import com.alanturing.lookeo_movil.core.ui.icons.favoriteBold
import com.alanturing.lookeo_movil.core.ui.components.LookeoBottomBar
import com.alanturing.lookeo_movil.core.ui.components.LookeoTopBar
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGold
import com.alanturing.lookeo_movil.core.ui.theme.LookeoBlack
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGray
import com.alanturing.lookeo_movil.core.ui.theme.LookeoWhite
import com.alanturing.lookeo_movil.core.ui.theme.LookeoDarkSurface
import com.alanturing.lookeo_movil.features.wardrobe.ui.PrendaCard
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit

@Composable
fun FavoritesScreen(
    onNavigateToProfile: () -> Unit,
    onNavigateToWardrobe: () -> Unit,
    onNavigateToOutfits: () -> Unit,
    onNavigateToHome: () -> Unit,
	onNavigateToItemDetail: (Int) -> Unit,
	onNavigateToOutfitDetail: (Int) -> Unit,
	viewModel: FavoritesViewModel = hiltViewModel(),
) {
	val items by viewModel.items.collectAsStateWithLifecycle()
	val favoriteItems by viewModel.favoriteItems.collectAsStateWithLifecycle()
	val favoriteOutfits by viewModel.favoriteOutfits.collectAsStateWithLifecycle()
	val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            LookeoTopBar()
        },
        bottomBar = {
            LookeoBottomBar(
                selectedTab = "favorites",
                onNavigateToHome = onNavigateToHome,
                onNavigateToWardrobe = onNavigateToWardrobe,
                onNavigateToFavorites = {},
                onNavigateToProfile = onNavigateToProfile
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LookeoBlack)
                .padding(innerPadding)
                .padding(16.dp)
				.verticalScroll(rememberScrollState())
        ) {
            Text(
				"TU SELECCIÓN PERSONAL", 
				color = LookeoGold, 
				style = MaterialTheme.typography.labelMedium, 
				modifier = Modifier.padding(bottom = 12.dp))
            Text(
				"Favoritos", 
				color = LookeoWhite, 
				style = MaterialTheme.typography.displaySmall, 
				modifier = Modifier.padding(bottom = 12.dp))
            Text(
				"Tus prendas y looks preferidos, a mano.", 
				color = LookeoGray, 
				style = MaterialTheme.typography.labelMedium, 
				modifier = Modifier.padding(bottom = 12.dp))
			
			OutlinedTextField(
				value = searchQuery,
				onValueChange = { viewModel.onSearchQueryChanged(it) },
				placeholder = { Text("Buscar en tus favoritos...", color = LookeoGray) },
				modifier = Modifier.fillMaxWidth(),
				singleLine = true,
				colors = OutlinedTextFieldDefaults.colors(
					focusedContainerColor = LookeoDarkSurface,
					unfocusedContainerColor = LookeoDarkSurface,
					focusedBorderColor = Color.Transparent,
					unfocusedBorderColor = Color.Transparent,
					focusedTextColor = LookeoWhite,
					unfocusedTextColor = LookeoWhite,
				),
				shape = RoundedCornerShape(12.dp),
			)

			Spacer(modifier = Modifier.height(16.dp))

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalAlignment = Alignment.CenterVertically,
			) {
				Text(
					text = "Prendas favoritas",
					color = LookeoWhite,
					style = MaterialTheme.typography.titleMedium,
				)
				Text(
					text = "${favoriteItems.size} prendas",
					color = LookeoGold,
					style = MaterialTheme.typography.labelSmall,
				)
			}

			Spacer(modifier = Modifier.height(12.dp))

			if (favoriteItems.isEmpty()) {
				Text(
					text = if (searchQuery.isBlank()) {
						"Aún no tienes prendas favoritas"
					} else {
						"No hay prendas favoritas con esta búsqueda"
					},
					color = LookeoGray,
					style = MaterialTheme.typography.bodyMedium,
				)
			} else {
				favoriteItems.chunked(2).forEach { rowItems ->
					Row(
						modifier = Modifier.fillMaxWidth(),
						horizontalArrangement = Arrangement.spacedBy(12.dp),
					) {
						rowItems.forEach { item ->
							Column(modifier = Modifier.weight(1f)) {
								PrendaCard(
									item = item,
									onClick = { onNavigateToItemDetail(item.id) },
									onFavoriteClick = { viewModel.onFavoriteItemChanged(item) },
								)
							}
						}
						if (rowItems.size == 1) {
							Spacer(modifier = Modifier.weight(1f))
						}
					}
					Spacer(modifier = Modifier.height(12.dp))
				}
			}

			Spacer(modifier = Modifier.height(20.dp))

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.SpaceBetween,
				verticalAlignment = Alignment.CenterVertically,
			) {
				Text(
					text = "Outfits favoritos",
					color = LookeoWhite,
					style = MaterialTheme.typography.titleMedium,
				)
				Text(
					text = "${favoriteOutfits.size} outfits",
					color = LookeoGold,
					style = MaterialTheme.typography.labelSmall,
				)
			}

			Spacer(modifier = Modifier.height(12.dp))

			if (favoriteOutfits.isEmpty()) {
				Text(
					text = if (searchQuery.isBlank()) {
						"Aún no tienes outfits favoritos"
					} else {
						"No hay outfits favoritos con esta búsqueda"
					},
					color = LookeoGray,
					style = MaterialTheme.typography.bodyMedium,
				)
			} else {
				favoriteOutfits.chunked(2).forEach { rowOutfits ->
					Row(
						modifier = Modifier.fillMaxWidth(),
						horizontalArrangement = Arrangement.spacedBy(12.dp),
					) {
						rowOutfits.forEach { outfit ->
							Column(modifier = Modifier.weight(1f)) {
								val garmentSummary = outfit.itemIds
									.mapNotNull { itemId ->
										items.find { it.id == itemId }?.tipo
									}
									.joinToString(" · ")
								
								FavoriteOutfitCard(
									outfit = outfit,
									garmentSummary = garmentSummary,
									onClick = { onNavigateToOutfitDetail(outfit.id) },
									onFavoriteClick = { viewModel.onFavoriteOutfitChanged(outfit) },
								)
							}
						}
						if (rowOutfits.size == 1) {
							Spacer(modifier = Modifier.weight(1f))
						}
					}
					Spacer(modifier = Modifier.height(12.dp))
				}
			}
        }
    }
}

@Composable
fun FavoriteOutfitCard(
	outfit: Outfit,
	garmentSummary: String,
	onClick: () -> Unit,
	onFavoriteClick: () -> Unit = {},
) {
	Card(
		onClick = onClick,
		shape = RoundedCornerShape(12.dp),
		colors = CardDefaults.cardColors(containerColor = LookeoBlack),
		modifier = Modifier.fillMaxWidth(),
	) {
		Column(modifier = Modifier.padding(10.dp)) {
			if (!outfit.imageUrl.isNullOrEmpty()) {
				Box(
					modifier = Modifier
						.fillMaxWidth()
						.height(130.dp)
				) {
					AsyncImage(
						model = outfit.imageUrl,
						contentDescription = outfit.name,
						contentScale = ContentScale.Crop,
						modifier = Modifier
							.fillMaxSize()
							.clip(RoundedCornerShape(8.dp))
					)

					IconButton(
						onClick = { onFavoriteClick() },
						modifier = Modifier
							.align(Alignment.TopEnd)
							.padding(4.dp)
							.size(20.dp)
							.background(
								color = if (outfit.favorite) LookeoGold else Color.Black.copy(alpha = 0.7f),
								shape = CircleShape
							)
					) {
						Icon(
							imageVector = if (outfit.favorite) favoriteBold else favorite,
							contentDescription = "Favorito",
							tint = if (outfit.favorite) LookeoBlack else LookeoWhite,
							modifier = Modifier.size(20.dp)
						)
					}
				}
				Spacer(modifier = Modifier.height(8.dp))
			}
			if (outfit.style.isNotEmpty()) {
				Text(
					text = outfit.style.uppercase(),
					color = LookeoGold,
					style = MaterialTheme.typography.labelSmall,
				)
			}
			Text(
				text = outfit.name,
				color = LookeoWhite,
				style = MaterialTheme.typography.titleMedium,
			)
			if (garmentSummary.isNotEmpty()) {
				Text(
					text = garmentSummary,
					color = LookeoGray,
					style = MaterialTheme.typography.labelSmall,
				)
			}
		}
	}
}
