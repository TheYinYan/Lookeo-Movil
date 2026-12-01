package com.alanturing.lookeo_movil.features.profile.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.alanturing.lookeo_movil.core.ui.components.LookeoTopBar
import com.alanturing.lookeo_movil.core.ui.theme.*
import com.alanturing.lookeo_movil.features.auth.data.model.User

@Composable
fun ProfileScreen(
    onNavigateBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToLogin: () -> Unit,
    onNavigateToOutfits: () -> Unit,
    onNavigateToSettings: () -> Unit,
) {
    val viewModel: ProfileViewModel = hiltViewModel()
    val user by viewModel.valueUser.collectAsStateWithLifecycle(null)
    val items by viewModel.items.collectAsStateWithLifecycle(null)
    var confirmLogout by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { LookeoTopBar(onBackClick = onNavigateBack, "Perfil") }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LookeoBlack)
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            user?.let {
                ContainerUser(it)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(LookeoDarkSurface)
                    .border(
                        width = 1.dp,
                        color = LookeoGray.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ContainerStatistics(statistics = items?.size?:0, name = "Prendas")

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(30.dp)
                        .background(LookeoGray.copy(alpha = 0.2f))
                )
                // Se Simula Ya que todavia no hay Outfits
                ContainerStatistics(statistics = 0, name = "Conjuntos guardados")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(LookeoDarkSurface)
                    .border(
                        width = 1.dp,
                        color = LookeoGray.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(12.dp)
                    )
            ) {

                ProfileButton(
                    icon = Icons.Outlined.Home,
                    text = "Inicio",
                    onClick = onNavigateToHome
                )
                HorizontalDivider(color = LookeoGray.copy(alpha = 0.1f))

                ProfileButton(
                    icon = Icons.Outlined.Checkroom,
                    text = "Mis Outfit",
                    onClick = onNavigateToOutfits
                )
                HorizontalDivider(color = LookeoGray.copy(alpha = 0.1f))

                ProfileButton(
                    icon = Icons.Outlined.Settings,
                    text = "Ajustes",
                    onClick = onNavigateToSettings
                )
                HorizontalDivider(color = LookeoGray.copy(alpha = 0.1f))

                ProfileButton(
                    icon = Icons.AutoMirrored.Outlined.Logout,
                    text = "Cerrar sesión",
                    onClick = { confirmLogout = true }
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text("LOOKEO · TU ESTILO, A TU MANERA", color = LookeoGray, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(bottom = 12.dp))
        }
    }

    if (confirmLogout) {
        ConfirmLogout(
            onDismiss = { confirmLogout = false },
            onConfirm = {
                confirmLogout = false
                viewModel.logout { onNavigateToLogin() }
            }
        )
    }
}

@Composable
fun ContainerUser(user: User) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
                .background(LookeoDarkSurface),
            contentAlignment = Alignment.Center
        ) {
            if (!user.imageUrl.isNullOrBlank()) {
                AsyncImage(
                    model = user.imageUrl,
                    contentDescription = user.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(
                    imageVector = Icons.Outlined.Person,
                    contentDescription = null,
                    tint = LookeoGold,
                    modifier = Modifier.size(48.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = user.name,
            color = LookeoWhite,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = user.email,
            color = LookeoGray,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun ContainerStatistics(
    statistics: Int,
    name: String,
){
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "${statistics}",
            color = LookeoGold,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = name,
            color = LookeoGray,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
fun ProfileButton(
    icon: ImageVector,
    text: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = LookeoGold,
            modifier = Modifier.size(24.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = text,
            color = LookeoWhite,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium,
        )
    }
}

@Composable
fun ConfirmLogout(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = LookeoDarkSurface,
        icon = {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(LookeoBlack, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    imageVector = Icons.AutoMirrored.Outlined.Logout,
                    contentDescription = "cerrar sesión",
                    tint = LookeoGold
                )
            }
        },
        title = {
            Text(
                text = "¿Seguro que quieres cerrar sesión?",
                style = MaterialTheme.typography.titleLarge,
                color = LookeoWhite,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Text(
                text = "Tu armario y tus conjuntos seguirán aquí cuando vuelvas.",
                style = MaterialTheme.typography.bodyMedium,
                color = LookeoGray,
                textAlign = TextAlign.Center
            )
        },
        confirmButton = {
            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = LookeoGold,
                    contentColor = LookeoBlack
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Cerrar sesión",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    )
}
