package com.alanturing.lookeo_movil.features.items.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.alanturing.lookeo_movil.core.ui.components.LookeoTopBar
import com.alanturing.lookeo_movil.core.ui.theme.LookeoBlack
import com.alanturing.lookeo_movil.core.ui.theme.LookeoDarkSurface
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGold
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGray
import com.alanturing.lookeo_movil.core.ui.theme.LookeoWhite

@Composable
fun ItemDetailScreen(
	onNavigateToWardrobe: () -> Unit,
	viewModel: ItemDetailViewModel = hiltViewModel(),
) {
	val uiState by viewModel.uiState.collectAsStateWithLifecycle()
	var showDeleteDialog by remember { mutableStateOf(false) }

	LaunchedEffect(uiState.isSuccess) {
		if (uiState.isSuccess) {
			viewModel.resetSuccessState()
			onNavigateToWardrobe()
		}
	}

	Scaffold(
		topBar = {
			LookeoTopBar(onNavigateToWardrobe)
		},
	) { innerPadding ->
		Column(
			modifier = Modifier
				.fillMaxSize()
				.background(LookeoBlack)
				.padding(innerPadding)
				.padding(16.dp)
				.imePadding()
				.verticalScroll(rememberScrollState()),
		) {
			Text(
				text = "Editar prenda",
				color = LookeoWhite,
				style = MaterialTheme.typography.displaySmall,
				modifier = Modifier.padding(bottom = 12.dp),
			)
			Text(
				text = "Ajusta las etiquetas y guarda los cambios.",
				color = LookeoGray,
				style = MaterialTheme.typography.labelMedium,
				modifier = Modifier.padding(bottom = 12.dp),
			)

			if (!uiState.isLoaded && uiState.errorMessage == null) {
				CircularProgressIndicator(color = LookeoGold)
				return@Column
			}

			AsyncImage(
				model = uiState.imageUrl,
				contentDescription = "Suba Una Imagen",
				contentScale = ContentScale.Crop,
				modifier = Modifier
					.fillMaxWidth()
					.height(130.dp)
					.clip(RoundedCornerShape(8.dp))
			)

			Spacer(modifier = Modifier.height(16.dp))

			BotonesFoto()

			Spacer(modifier = Modifier.height(16.dp))

			Text("Fondo liso · Prenda completa · Buena luz", color = LookeoGray, style = MaterialTheme.typography.labelMedium,  modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)

			Spacer(modifier = Modifier.height(16.dp))

			val tiposDisponibles = viewModel.tiposPorCategoria[uiState.category] ?: emptyList()

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.spacedBy(12.dp),
			) {
				DropdownField(
					label = "Categoria",
					selectedOption = uiState.category.ifBlank { "Selecciona" },
					options = listOf("Parte superior", "Parte inferior", "Calzado", "Complementos"),
					onOptionSelected = { viewModel.onCategoryChanged(it) },
					modifier = Modifier.weight(1f),
				)
				DropdownField(
					label = "Tipo",
					selectedOption = uiState.tipo.ifBlank { "Selecciona" },
					options = tiposDisponibles,
					onOptionSelected = { viewModel.onTipoChanged(it) },
					modifier = Modifier.weight(1f),
				)
			}

			Spacer(modifier = Modifier.height(16.dp))

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.spacedBy(12.dp),
			) {
				DropdownField(
					label = "Color",
					selectedOption = uiState.color.ifBlank { "Selecciona" },
					options = listOf("Blanco", "Negro", "Azul", "Rojo"),
					onOptionSelected = { viewModel.onColorChanged(it) },
					modifier = Modifier.weight(1f),
				)
				DropdownField(
				label = "Temporada",
				selectedOption = uiState.temporada.ifBlank { "Selecciona" },
				options = listOf("Primavera", "Verano", "Otoño", "Invierno"),
				onOptionSelected = { viewModel.onTemporadaChanged(it) },
				modifier = Modifier.weight(1f),
				)
			}

			Spacer(modifier = Modifier.height(16.dp))

			Row(
				modifier = Modifier.fillMaxWidth(),
				horizontalArrangement = Arrangement.spacedBy(12.dp),
			) {
				DropdownField(
					label = "Ocasión",
					selectedOption = uiState.ocasion.ifBlank { "Selecciona" },
					options = listOf("Casual", "Formal", "Deportivo"),
					onOptionSelected = { viewModel.onOcasionChanged(it) },
					modifier = Modifier.weight(1f),
				)
			}

			Spacer(modifier = Modifier.height(16.dp))

			OutlinedTextField(
				value = uiState.notas,
				onValueChange = { viewModel.onNotasChanged(it) },
				placeholder = { Text("Notas adicionales...", color = LookeoGray, fontSize = 12.sp) },
				modifier = Modifier
					.fillMaxWidth()
					.height(100.dp),
				colors = OutlinedTextFieldDefaults.colors(
					focusedContainerColor = LookeoDarkSurface,
					unfocusedContainerColor = LookeoDarkSurface,
					focusedBorderColor = Color.Transparent,
					unfocusedBorderColor = Color.Transparent,
					focusedTextColor = LookeoWhite,
					unfocusedTextColor = LookeoWhite,
				),
				shape = RoundedCornerShape(12.dp),
				textStyle = TextStyle(fontSize = 12.sp)
			)

			uiState.errorMessage?.let { error ->
				Text(
					text = error,
					color = MaterialTheme.colorScheme.error,
					style = MaterialTheme.typography.bodySmall,
					modifier = Modifier.padding(top = 8.dp),
				)
			}

			Spacer(modifier = Modifier.height(16.dp))

			Button(
				onClick = { viewModel.onFavoriteChanged() },
				modifier = Modifier.fillMaxWidth(),
				colors = ButtonDefaults.buttonColors(
					containerColor = LookeoDarkSurface,
					contentColor = LookeoWhite,
				),
			) {
				Text(if (uiState.favorite) "Quitar de favoritos" else "Añadir a favoritos")
			}

			Spacer(modifier = Modifier.height(16.dp))

			Button(
				onClick = { viewModel.saveItem() },
				enabled = !uiState.isLoading && uiState.isLoaded,
				modifier = Modifier
					.fillMaxWidth()
					.height(56.dp),
				colors = ButtonDefaults.buttonColors(containerColor = LookeoGold),
				shape = RoundedCornerShape(12.dp),
			) {
				if (uiState.isLoading) {
					CircularProgressIndicator(
						color = LookeoBlack,
						modifier = Modifier.size(24.dp),
						strokeWidth = 2.dp,
					)
				} else {
					Text("Guardar cambios", color = LookeoBlack)
				}
			}

			Spacer(modifier = Modifier.height(16.dp))

			Button(
				onClick = { showDeleteDialog = true },
				enabled = !uiState.isLoading,
				modifier = Modifier.fillMaxWidth(),
				colors = ButtonDefaults.buttonColors(
					containerColor = LookeoDarkSurface,
					contentColor = LookeoWhite,
				),
			) {
				Text("Borrar Prenda")
			}
		}



		if (showDeleteDialog) {
			AlertDialog(
				onDismissRequest = { showDeleteDialog = false },
				containerColor = LookeoDarkSurface,
				title = {
					Text("¿Borrar este Prenda?", color = LookeoWhite)
				},
				text = {
					Text("Esta acción no se puede deshacer.", color = LookeoGray)
				},
				confirmButton = {
					TextButton(
						onClick = {
							showDeleteDialog = false
							viewModel.deleteItem()
						}
					) {
						Text("Borrar", color = LookeoGold)
					}
				},
				dismissButton = {
					TextButton(onClick = { showDeleteDialog = false }) {
						Text("Cancelar", color = LookeoWhite)
					}
				},
			)
		}
	}
}
