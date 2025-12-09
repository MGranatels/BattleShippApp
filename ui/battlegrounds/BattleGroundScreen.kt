package com.mario.battleship.ui.battlegrounds

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.mario.battleship.ui.theme.BattleshipTheme

@Composable
fun BattleGroundScreen(onBack: () -> Unit) {

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BattleshipTheme {
        BattleGroundScreen(
            onBack = {},
        )
    }
}
