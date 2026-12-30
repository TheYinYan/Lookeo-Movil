package com.alanturing.lookeo_movil.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.alanturing.lookeo_movil.features.auth.ui.AuthUiState
import com.alanturing.lookeo_movil.features.auth.ui.AuthViewModel
import com.alanturing.lookeo_movil.features.auth.ui.LoginScreen
import com.alanturing.lookeo_movil.features.auth.ui.RegisterScreen
import com.alanturing.lookeo_movil.features.home.ui.HomeScreen
import com.alanturing.lookeo_movil.features.profile.ui.ProfileScreen
import com.alanturing.lookeo_movil.features.outfits.ui.OutfitsScreen
import com.alanturing.lookeo_movil.features.wardrobe.ui.WardrobeScreen
import com.alanturing.lookeo_movil.features.favorites.ui.FavoritesScreen
import com.alanturing.lookeo_movil.features.items.ui.NewItemScreen
import com.alanturing.lookeo_movil.features.outfits.ui.NewOutfitScreen
import com.alanturing.lookeo_movil.features.outfits.ui.OutfitDetailScreen
import com.alanturing.lookeo_movil.features.items.ui.ItemDetailScreen
import com.alanturing.lookeo_movil.features.settings.ui.SettingsScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {

    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        authViewModel.checkSession()
    }

    val startDestination = when (authState) {
        AuthUiState.Loading -> null
        AuthUiState.Authenticated -> Routes.Home
        AuthUiState.Unauthenticated -> Routes.Login
    }

    if (startDestination != null) {
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = modifier
        ) {

            composable<Routes.Register> {
                RegisterScreen(
                    onNavigateToHome = { navController.navigate(Routes.Home) },

                    onNavigateToLogin = { navController.navigate(Routes.Login) }
                )
            }

            composable<Routes.Login> {
                LoginScreen(
                    onNavigateToHome = { navController.navigate(Routes.Home) },
                    onNavigateToRegister = { navController.navigate(Routes.Register) }
                )
            }

            composable<Routes.Home> {
                HomeScreen(
                    onNavigateToProfile = { navController.navigate(Routes.Profile) },
                    onNavigateToWardrobe = { navController.navigate(Routes.Wardrobe) },
                    onNavigateToOutfits = { navController.navigate(Routes.Outfits) },
                    onNavigateToFavorites = { navController.navigate(Routes.Favorites) }
                )
            }

            composable<Routes.Profile> {
                ProfileScreen(
                    onNavigateToHome = { navController.navigate(Routes.Home) },
                    onNavigateToWardrobe = { navController.navigate(Routes.Wardrobe) },
                    onNavigateToFavorites = { navController.navigate(Routes.Favorites) },
                    onNavigateToLogin = { navController.navigate(Routes.Login) },
                    onNavigateToSettings = {navController.navigate(Routes.Settings)}
                )
            }

            composable<Routes.Wardrobe> {
                WardrobeScreen(
                    onNavigateToHome = { navController.navigate(Routes.Home) },
                    onNavigateToProfile = { navController.navigate(Routes.Profile) },
                    onNavigateToOutfits = { navController.navigate(Routes.Outfits) },
                    onNavigateToFavorites = { navController.navigate(Routes.Favorites) },
                    onNavigateToNewItem = { navController.navigate(Routes.NewItem) },
					onNavigateToItemDetail = { itemId ->
						navController.navigate(Routes.DetailItem(itemId = itemId.toString()))
					}
                )
            }

            composable<Routes.NewItem> {
                NewItemScreen(
                    onNavigateToWardrobe = { navController.navigate(Routes.Wardrobe) },
                )
            }

			composable<Routes.DetailItem> {
				ItemDetailScreen(
					onNavigateToWardrobe = { navController.popBackStack() },
				)
			}

            composable<Routes.Outfits> {
                OutfitsScreen(
                    onNavigateToHome = { navController.navigate(Routes.Home) },
                    onNavigateToProfile = { navController.navigate(Routes.Profile) },
                    onNavigateToWardrobe = { navController.navigate(Routes.Wardrobe) },
                    onNavigateToFavorites = { navController.navigate(Routes.Favorites) },
					onNavigateToNewOutfit = { navController.navigate(Routes.NewOutfit) },
					onNavigateToOutfitDetail = { outfitId ->
						navController.navigate(Routes.DetailOutfit(outfitId = outfitId.toString()))
					},
                )
            }

			composable<Routes.NewOutfit> { backStackEntry ->
				val pickedItemId by backStackEntry.savedStateHandle
					.getStateFlow<Int?>("pickedItemId", null)
					.collectAsStateWithLifecycle()
				NewOutfitScreen(
					onNavigateToOutfits = { navController.navigate(Routes.Outfits) },
					onNavigateToWardrobePicker = { category ->
						navController.navigate(Routes.WardrobePicker(category = category))
					},
					pickedItemId = pickedItemId,
					onPickedItemConsumed = {
						backStackEntry.savedStateHandle.remove<Int>("pickedItemId")
					},
				)
			}

			composable<Routes.WardrobePicker> { backStackEntry ->
				val route = backStackEntry.toRoute<Routes.WardrobePicker>()

				WardrobeScreen(
					onNavigateToHome = { navController.navigate(Routes.Home) },
					onNavigateToOutfits = { navController.navigate(Routes.Outfits) },
					onNavigateToFavorites = { navController.navigate(Routes.Favorites) },
					onNavigateToProfile = { navController.navigate(Routes.Profile) },
					onNavigateToNewItem = { navController.navigate(Routes.NewItem) },
					onNavigateToItemDetail = { itemId ->
						navController.navigate(Routes.DetailItem(itemId = itemId.toString()))
					},
					pickerCategory = route.category,
					onItemPicked = { itemId ->
						navController.previousBackStackEntry
							?.savedStateHandle
							?.set("pickedItemId", itemId)
						navController.popBackStack()
					},
					onNavigateBack = { navController.popBackStack() },
				)
			}

			composable<Routes.DetailOutfit> { backStackEntry ->
				val pickedItemId by backStackEntry.savedStateHandle
					.getStateFlow<Int?>("pickedItemId", null)
					.collectAsStateWithLifecycle()

				OutfitDetailScreen(
					onNavigateToOutfits = { navController.popBackStack() },
					onNavigateToWardrobePicker = { category ->
						navController.navigate(Routes.WardrobePicker(category = category))
					},
					pickedItemId = pickedItemId,
					onPickedItemConsumed = {
						backStackEntry.savedStateHandle.remove<Int>("pickedItemId")
					},
				)
			}

            composable<Routes.Favorites> {
                FavoritesScreen(
                    onNavigateToHome = { navController.navigate(Routes.Home) },
                    onNavigateToProfile = { navController.navigate(Routes.Profile) },
                    onNavigateToWardrobe = { navController.navigate(Routes.Wardrobe) },
                    onNavigateToOutfits = { navController.navigate(Routes.Outfits) },
					onNavigateToItemDetail = { itemId ->
						navController.navigate(Routes.DetailItem(itemId = itemId.toString()))
					},
					onNavigateToOutfitDetail = { outfitId ->
						navController.navigate(Routes.DetailOutfit(outfitId = outfitId.toString()))
					},
                )
            }

            composable<Routes.Settings>{
                SettingsScreen(
                    onNavigateBack = { navController.popBackStack() },
                )
            }
        }
    }
}

