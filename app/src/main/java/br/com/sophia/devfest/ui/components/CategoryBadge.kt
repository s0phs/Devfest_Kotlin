package br.com.sophia.devfest.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import br.com.sophia.devfest.model.TalkCategory


@Composable
fun CategoryBadge(
    category: TalkCategory
) {

    val color = when (category) {
        TalkCategory.ANDROID -> Color(0xFFA4C639)
        TalkCategory.IOS -> Color(0xFFFA7343)
        TalkCategory.FLUTTER -> Color(0xFF42A5F5)
    }

    Text(
        text = category.name,
        color = Color.White,
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        style = MaterialTheme.typography.labelMedium
    )
}