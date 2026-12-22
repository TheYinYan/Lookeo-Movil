package com.alanturing.lookeo_movil.features.outfits.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alanturing.lookeo_movil.core.ui.components.LookeoTopBar
import com.alanturing.lookeo_movil.core.ui.theme.LookeoBlack
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGray
import com.alanturing.lookeo_movil.core.ui.theme.LookeoWhite
import com.alanturing.lookeo_movil.core.ui.theme.LookeoDarkSurface
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGold
import com.alanturing.lookeo_movil.features.items.ui.DropdownField
import coil.compose.AsyncImage

@Composable
fun OutfitDetailScreen(
    onNavigateToOutfits: () -> Unit,
	onNavigateToWardrobePicker: (String) -> Unit,
    pickedItemId: Int? = null,
    onPickedItemConsumed: () -> Unit = {},
    viewModel: OutfitDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val items by viewModel.items.collectAsStateWithLifecycle()
	LaunchedEffect(pickedItemId, items) {
		val id = pickedItemId ?: return@LaunchedEffect
		val item = items.find { it.id == id } ?: return@LaunchedEffect
		viewModel.onItemSelected(item)
		onPickedItemConsumed()
	}
	var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            viewModel.resetSuccessState()
            onNavigateToOutfits()
        }
    }

    Scaffold(
        topBar = {
            LookeoTopBar(onBackClick = onNavigateToOutfits)
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LookeoBlack)
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
        ) {
            when {
                uiState.errorMessage != null && !uiState.isLoaded -> {
                    Text(
                        text = uiState.errorMessage ?: "",
                        color = Color.Red,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                !uiState.isLoaded -> {
                    Text(
                        text = "Cargando outfit...",
                        color = LookeoWhite,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                else -> {
                    Text(
                        text = "Editar outfit",
                        color = LookeoWhite,
                        style = MaterialTheme.typography.displaySmall,
                        modifier = Modifier.padding(bottom = 12.dp),
                    )

                    AsyncImage(
                        model = uiState.imageUrl,
                        contentDescription = uiState.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp)
                            .clip(RoundedCornerShape(8.dp)),
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = uiState.name,
                        onValueChange = { viewModel.onNameChanged(it) },
                        placeholder = { Text("Nombre del outfit", color = LookeoGray) },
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

                    OutlinedTextField(
                        value = uiState.description,
                        onValueChange = { viewModel.onDescriptionChanged(it) },
                        placeholder = { Text("Descripción (opcional)", color = LookeoGray) },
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
                    )

                    Spacer(modifier = Modifier.height(16.dp))

					DropdownField(
                        label = "Temporada",
                        selectedOption = uiState.season,
                        options = listOf("Primavera", "Verano", "Otoño", "Invierno"),
                        onOptionSelected = { viewModel.onSeasonChanged(it) },
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    DropdownField(
                        label = "Estilo",
                        selectedOption = uiState.style,
                        options = listOf("Casual", "Formal", "Deportivo"),
                        onOptionSelected = { viewModel.onStyleChanged(it) },
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(16.dp))

					Text(
                        text = "Prendas",
                        color = LookeoWhite,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 8.dp),
                    )
                    Text(
                        text = "Elige 1 parte superior, 1 parte inferior, 1 calzado y, si quieres, 1 complemento.",
                        color = LookeoGray,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 12.dp),
                    )

                    val categories = listOf("Parte superior", "Parte inferior", "Calzado", "Complementos")

					categories.forEach { category ->
						val selectedItem = items.find {
							it.id in uiState.selectedItemIds && it.category == category
						}

						Text(
							text = category,
							color = LookeoGold,
							style = MaterialTheme.typography.labelMedium,
							modifier = Modifier.padding(top = 8.dp, bottom = 8.dp),
						)

						Card(
							onClick = { onNavigateToWardrobePicker(category) },
							shape = RoundedCornerShape(12.dp),
							colors = CardDefaults.cardColors(containerColor = LookeoDarkSurface),
							modifier = Modifier
								.fillMaxWidth()
								.padding(bottom = 8.dp),
						) {
							if (selectedItem == null) {
								Text(
									text = if (category == "Complementos") {
										"Elegir complemento (opcional)"
									} else {
										"Elegir ${category.lowercase()}"
									},
									color = LookeoWhite,
									style = MaterialTheme.typography.bodyMedium,
									modifier = Modifier.padding(12.dp),
								)
							} else {
								Row(
									modifier = Modifier.padding(12.dp),
									verticalAlignment = Alignment.CenterVertically,
								) {
									if (!selectedItem.imageUrl.isNullOrEmpty()) {
										AsyncImage(
											model = selectedItem.imageUrl,
											contentDescription = selectedItem.tipo,
											contentScale = ContentScale.Crop,
											modifier = Modifier
												.size(56.dp)
												.clip(RoundedCornerShape(8.dp)),
										)
										Spacer(modifier = Modifier.size(12.dp))
									}
									Text(
										text = selectedItem.tipo,
										color = LookeoWhite,
										style = MaterialTheme.typography.bodyMedium,
									)
								}
							}
						}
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

                    uiState.errorMessage?.let { error ->
                        Text(
							text = error,
                            color = Color.Red,
					        style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 8.dp),
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { viewModel.saveOutfit() },
                        enabled = !uiState.isLoading,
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
                        Text("Borrar outfit")
                    }
                }
            }
        }
    }

	if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            containerColor = LookeoDarkSurface,
            title = {
                Text("¿Borrar este outfit?", color = LookeoWhite)
            },
            text = {
                Text("Esta acción no se puede deshacer.", color = LookeoGray)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        viewModel.deleteOutfit()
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