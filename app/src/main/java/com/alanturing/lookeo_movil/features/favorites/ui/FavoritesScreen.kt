package com.alanturing.lookeo_movil.features.favorites.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alanturing.lookeo_movil.core.ui.components.LookeoBottomBar
import com.alanturing.lookeo_movil.core.ui.components.LookeoTopBar
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGold
import com.alanturing.lookeo_movil.core.ui.theme.LookeoBlack
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGray
import com.alanturing.lookeo_movil.core.ui.theme.LookeoWhite
import com.alanturing.lookeo_movil.core.ui.theme.LookeoDarkSurface
import com.alanturing.lookeo_movil.features.wardrobe.ui.PrendaCard

@Composable
fun FavoritesScreen(
    onNavigateToProfile: () -> Unit,
    onNavigateToWardrobe: () -> Unit,
    onNavigateToOutfits: () -> Unit,
    onNavigateToHome: () -> Unit,
	viewModel: FavoritesViewModel = hiltViewModel(),
) {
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
									onClick = {},
									onFavoriteClick = {},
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
				favoriteOutfits.forEach { outfit ->
					Text(
						text = outfit.name,
						color = LookeoWhite,
						style = MaterialTheme.typography.bodyMedium,
					)
				}
			}
        }
    }
}
