package com.alanturing.lookeo_movil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.alanturing.lookeo_movil.core.navigation.AppNavHost
import com.alanturing.lookeo_movil.core.ui.theme.LookeoMovilTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel by viewModels<AppGlobalViewModel>()
        var mode:Boolean = false
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                if (viewModel.uiState is AppUiState.Loaded)
                    mode = (viewModel.uiState as AppUiState.Loaded).darkMode
            }
        }
        setContent {
            LookeoMovilTheme(
                darkTheme = mode
            ) {
                // A lo mejor meter el Scaffold dentro de AppNavHost
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   AppNavHost(
                       modifier = Modifier.consumeWindowInsets(innerPadding).padding(innerPadding),
                   )
                }
            }
        }
    }
}
