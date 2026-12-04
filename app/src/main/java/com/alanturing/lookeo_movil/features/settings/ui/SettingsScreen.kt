package com.alanturing.lookeo_movil.features.settings.ui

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alanturing.lookeo_movil.R
import com.alanturing.lookeo_movil.core.ui.components.LookeoTopBar
import com.alanturing.lookeo_movil.core.ui.icons.mail
import com.alanturing.lookeo_movil.core.ui.icons.personbold
import com.alanturing.lookeo_movil.core.ui.theme.LookeoBlack
import com.alanturing.lookeo_movil.core.ui.theme.LookeoDarkGrey
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGold
import com.alanturing.lookeo_movil.core.ui.theme.LookeoGray
// Importamos el DropdownField desde el paquete de items
import com.alanturing.lookeo_movil.features.items.ui.DropdownField

@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val user by viewModel.valueUser.collectAsStateWithLifecycle(null)

    Scaffold(
        topBar = { LookeoTopBar(onBackClick = onNavigateBack, "Ajustes") }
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
                text = "LOOKEO · TU ESTILO, A TU MANERA",
                color = LookeoGray,
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("PREFERENCIAS", color = LookeoGold, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(bottom = 12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                DropdownField(
                    label = "Tema",
                    selectedOption = uiState.tema,
                    options = listOf("Oscuro", "Claro"),
                    onOptionSelected = { viewModel.onTemaChanged(it) },
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                DropdownField(
                    label = "Notificaciones",
                    selectedOption = uiState.notificaciones,
                    options = listOf("Todas", "Solo la del outfit del dia"),
                    onOptionSelected = { viewModel.onNotificacionesChanged(it) },
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Cuenta", color = LookeoGold, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(bottom = 12.dp))

            val textFieldsModifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)

            Text(
                text = stringResource(id = R.string.register_user_label),
                style = MaterialTheme.typography.bodyMedium,
                color = LookeoGray,
            )

            TextField(
                modifier = textFieldsModifier,
                value = uiState.name,
                onValueChange = { viewModel.onNameChanged(it) },
                placeholder = { Text(stringResource(id = R.string.register_user_placeholder)) },
                leadingIcon = { Icon(personbold, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = LookeoDarkGrey
                )
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = stringResource(id = R.string.register_email_label),
                style = MaterialTheme.typography.bodyMedium,
                color = LookeoGray,
            )
            TextField(
                modifier = textFieldsModifier,
                value = uiState.email,
                onValueChange = { viewModel.onEmailChanged(it) },
                placeholder = { Text(stringResource(id = R.string.register_email_placeholder)) },
                leadingIcon = { Icon(mail, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    unfocusedIndicatorColor = Color.Transparent,
                    unfocusedContainerColor = LookeoDarkGrey
                )
            )

            Spacer(Modifier.height(16.dp))

            var isDiseble = uiState.name != user?.name || uiState.email != user?.email

            Button(
                onClick = { viewModel.saveProfile { onNavigateBack() } },
                modifier = Modifier.fillMaxWidth(),
                enabled = isDiseble,
                colors = ButtonDefaults.buttonColors(containerColor = LookeoGold)
            ) {
                Text("Guardar cambios", color = LookeoBlack)
            }

            Spacer(Modifier.height(16.dp))

            Text("INFORMACIÓN", color = LookeoGold, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(bottom = 12.dp))

            Text("Acerca de Lookeo Versión 1.0.0", color = LookeoGray, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(bottom = 12.dp))


        }
    }
}