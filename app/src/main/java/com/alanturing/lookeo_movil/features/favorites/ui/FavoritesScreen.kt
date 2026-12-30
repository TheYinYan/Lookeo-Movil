package com.alanturing.lookeo_movil.features.favorites.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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

			Text(
				text = "${favoriteItems.size} prendas favoritas",
				color = LookeoWhite,
			)
			Text(
				text = "${favoriteOutfits.size} outfits favoritos",
				color = LookeoWhite,
			)
        }
    }
}
