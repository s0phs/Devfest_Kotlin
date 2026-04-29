package br.com.sophia.devfest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.com.sophia.devfest.navigation.AppNavigation
import br.com.sophia.devfest.ui.theme.DevfestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DevfestTheme {
                AppNavigation()
            }
        }
    }
}

