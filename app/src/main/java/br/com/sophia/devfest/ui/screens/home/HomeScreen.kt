package br.com.sophia.devfest.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import br.com.sophia.devfest.data.devFestTalks
import br.com.sophia.devfest.model.Talk
import br.com.sophia.devfest.ui.components.DevFestTopBar
import br.com.sophia.devfest.ui.components.TalkCard

@Composable
fun HomeScreen(
    email: String,
    onAboutClick: () -> Unit,
    onTalkClick: (Talk) -> Unit,
    onLogoutClick: () -> Unit
) {
    Scaffold(
        topBar = {
            DevFestTopBar(
                title = "DevFest",
                actions = {
                    IconButton(
                        onClick = onAboutClick
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Sobre"
                        )
                    }

                    IconButton(
                        onClick = onLogoutClick
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Logout"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp)
        ) {

            Text(
                text = "Olá, $email",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Bem-vindo ao app do DevFest.",
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                item {
                    Text(
                        text = "Palestras",
                        style = MaterialTheme.typography.titleLarge
                    )
                }

                items(devFestTalks) { speaker ->
                    TalkCard(
                        talk = speaker,
                        onClick = { onTalkClick(speaker) }
                    )
                }
            }
        }
    }
}