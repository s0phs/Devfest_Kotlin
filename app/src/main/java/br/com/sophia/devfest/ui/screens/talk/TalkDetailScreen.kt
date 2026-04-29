package br.com.sophia.devfest.ui.screens.talk

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.PhoneIphone
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import br.com.sophia.devfest.model.Talk
import br.com.sophia.devfest.model.TalkCategory
import br.com.sophia.devfest.ui.components.DevFestTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TalkDetailScreen(
    talk: Talk?,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            DevFestTopBar(
                title = "Detalhe",
                showBackButton = true,
                onBackClick = onBackClick
            )
        },
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            if (talk == null) {
                Text("Nenhuma palestra encontrada")
            } else {
                Text(
                    text = talk.title,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .background(
                                color = Color(0xFFC5CAE9),
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = getCategoryIcon(talk.category),
                            contentDescription = null,
                            tint = Color(0xFF3F51B5)
                        )

                    }

                    Spacer(modifier = Modifier.size(12.dp))

                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = talk.speaker,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = talk.time,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Descrição",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = talk.description,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.4
                )

                Spacer(modifier = Modifier.weight(1f))
            }

        }
    }
}

private fun getCategoryIcon(
    category: TalkCategory
) = when (category) {
    TalkCategory.ANDROID -> Icons.Default.Android
    TalkCategory.IOS -> Icons.Default.PhoneIphone
    TalkCategory.FLUTTER -> Icons.Default.Code
}