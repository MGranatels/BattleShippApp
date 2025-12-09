package com.mario.battleship.ui.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mario.battleship.ui.theme.BattleshipTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigateToBattles: () -> Unit,
) {

}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BattleshipTheme {
        HomeScreen(
            onNavigateToBattles = {},
        )
    }
}
