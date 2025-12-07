package com.mario.battleship.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mario.battleship.R
import com.mario.battleship.ktx.sparkleAnimation
import com.mario.battleship.ui.components.ArcadeButton
import com.mario.battleship.ui.theme.BattleshipTheme
import com.mario.battleship.ui.theme.primaryContainerLight

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigateToBattles: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(id = R.drawable.black_ship),
                contentScale = ContentScale.FillBounds
            )
            .padding(50.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .weight(0.8f),
        ) {
            Text(
                modifier = Modifier.sparkleAnimation(),
                text = "Naval Dominion",
                style = MaterialTheme.typography.titleLarge,
                color = primaryContainerLight,
                fontSize = 40.sp
            )
        }

        Column(
            modifier = Modifier.weight(0.2f)
        ) {
            ArcadeButton(
                text = "Start Game",
            ) {
                onNavigateToBattles()
            }
            Spacer(modifier = Modifier.height(10.dp))
            ArcadeButton(
                text = "Options",
            ) {
                onNavigateToSettings()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BattleshipTheme {
        HomeScreen(
            onNavigateToBattles = {},
            onNavigateToSettings = {}
        )
    }
}
