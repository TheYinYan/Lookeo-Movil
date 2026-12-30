package com.alanturing.lookeo_movil.features.outfits.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.alanturing.lookeo_movil.core.ui.icons.favorite
import com.alanturing.lookeo_movil.core.ui.icons.favoriteBold
import com.alanturing.lookeo_movil.features.outfits.data.model.Outfit
import com.alanturing.lookeo_movil.core.ui.components.LookeoBottomBar
import com.alanturing.lookeo_movil.core.ui.components.LookeoTopBar
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGold
import com.alanturing.lookeo_movil.core.ui.theme.LookeoBlack
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGray
import com.alanturing.lookeo_movil.core.ui.theme.LookeoWhite
import com.alanturing.lookeo_movil.core.ui.theme.LookeoDarkSurface


@Composable
fun OutfitsScreen(
    onNavigateToHome: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToWardrobe: () -> Unit,
    onNavigateToFavorites: () -> Unit,
	onNavigateToNewOutfit: () -> Unit,
	onNavigateToOutfitDetail: (Int) -> Unit,
	viewModel: OutfitsViewModel = hiltViewModel(),
) {
	val outfits by viewModel.outfits.collectAsStateWithLifecycle()
	val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
	val selectedStyle by viewModel.selectedStyle.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            LookeoTopBar()
        },
        bottomBar = {
            LookeoBottomBar(
                selectedTab = "wardrobe",
                onNavigateToHome = onNavigateToHome,
                onNavigateToWardrobe = onNavigateToWardrobe,
                onNavigateToFavorites = onNavigateToFavorites,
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
        ) {
            Text(
				"Tu archivo de estilo", 
				color = LookeoGold, 
				style = MaterialTheme.typography.labelMedium, 
				modifier = Modifier.padding(bottom = 12.dp))

            Text(
				"Mis Outfits", 
				color = LookeoWhite, 
				style = MaterialTheme.typography.displaySmall, 
				modifier = Modifier.padding(bottom = 12.dp))

            Text(
				text = "${outfits.size} looks. Los que siempre funcionan.",
				color = LookeoGray,
				style = MaterialTheme.typography.labelMedium,
				modifier = Modifier.padding(bottom = 12.dp),
			)

			OutlinedTextField(
				value = searchQuery,
				onValueChange = { viewModel.onSearchQueryChanged(it) },
				placeholder = { Text("Buscar outfits..." , color = LookeoGray) },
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

            Spacer(modifier = Modifier.height(12.dp))

			val styles = listOf("Todos", "Casual", "Formal", "Deportivo")

			Row(
				horizontalArrangement = Arrangement.spacedBy(8.dp),
				modifier = Modifier.fillMaxWidth(),
			) {
				styles.forEach { style ->
					FilterChip(
						selected = selectedStyle == style,
						onClick = { viewModel.onStyleSelected(style) },
						label = { Text(style) },
						colors = FilterChipDefaults.filterChipColors(
							selectedContainerColor = LookeoGold,
							selectedLabelColor = LookeoBlack,
							containerColor = LookeoDarkSurface,
							labelColor = LookeoWhite,
						),
					)
				}
			}

			Spacer(modifier = Modifier.height(16.dp))

			Button(
				onClick = onNavigateToNewOutfit,
				colors = ButtonDefaults.buttonColors(
					containerColor = LookeoGold,
					contentColor = LookeoBlack,
				),
				modifier = Modifier.fillMaxWidth(),
			) {
				Text("Nuevo outfit")
			}

			Spacer(modifier = Modifier.height(16.dp))

			if (outfits.isEmpty()) {
				Text(
					text = if (searchQuery.isBlank() && selectedStyle == "Todos") {
						"Aún no tienes outfits"
					} else {
						"No hay outfits con esta búsqueda"
					},
					color = LookeoGray,
					style = MaterialTheme.typography.bodyMedium,
				)
			} else {
				LazyVerticalGrid(
					columns = GridCells.Fixed(2),
					verticalArrangement = Arrangement.spacedBy(12.dp),
					horizontalArrangement = Arrangement.spacedBy(12.dp),
					modifier = Modifier.fillMaxSize(),
				) {
					items(outfits, key = { it.id }) { outfit ->
						OutfitCard(
							outfit = outfit,
							onClick = { onNavigateToOutfitDetail(outfit.id) },
							onFavoriteClick = { viewModel.onFavoriteChanged(outfit) },
						)
					}
				}
			}

        }
    }
}

@Composable
fun OutfitCard(
	outfit: Outfit,
	onClick: () -> Unit,
	onFavoriteClick: () -> Unit = {}
) {
	Card(
		onClick = onClick,
		shape = RoundedCornerShape(12.dp),
		colors = CardDefaults.cardColors(containerColor = LookeoBlack),
		modifier = Modifier.fillMaxWidth()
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
						onClick = {
							onFavoriteClick()
						},
						modifier = Modifier
							.align(Alignment.TopEnd)
							.padding(4.dp)
							.size(24.dp)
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
			Text(
				text = outfit.name,
				color = LookeoWhite,
				style = MaterialTheme.typography.titleMedium,
			)
			if (outfit.style.isNotEmpty()) {
				Text(text = outfit.style, color = LookeoGold, style = MaterialTheme.typography.bodySmall)
			}
			if (outfit.season.isNotEmpty()) {
				Text(text = outfit.season, color = LookeoGray, style = MaterialTheme.typography.labelSmall)
			}
		}
	}
}