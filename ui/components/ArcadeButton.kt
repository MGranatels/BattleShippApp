package com.mario.battleship.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.mario.battleship.ui.theme.inversePrimaryLight
import com.mario.battleship.ui.theme.primaryLightMediumContrast
import com.mario.battleship.ui.theme.secondaryLightMediumContrast

@Composable
fun ArcadeButton(
    text: String,
    modifier: Modifier = Modifier,
    buttonSize: Size = Size(200f, 40f),
    onClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .size(buttonSize.width.dp, buttonSize.height.dp)
            .clickable(onClick = onClick)
            .clip(RoundedCornerShape(20.dp))
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        primaryLightMediumContrast,
                        secondaryLightMediumContrast
                    )
                )
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = text,
            color = inversePrimaryLight,
            style = MaterialTheme.typography.labelLarge,
        )
    }
}
