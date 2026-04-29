package br.com.sophia.devfest.ui.screens.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.sophia.devfest.ui.components.DevFestTopBar

@Composable
fun AboutScreen(
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            DevFestTopBar(
                title = "Sobre",
                showBackButton = true,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "O que é o Devfest?",
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "O DevFest é um evento de tecnologia com palestras, networking e conteúdos sobre desenvolvimento de software.",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}