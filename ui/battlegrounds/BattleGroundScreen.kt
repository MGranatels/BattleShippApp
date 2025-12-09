package com.mario.battleship.ui.battlegrounds

import android.util.Log
import android.widget.Space
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mario.battleship.R
import com.mario.battleship.data.ship.BattleShipMapEasy
import com.mario.battleship.data.ship.BattleShipMapHard
import com.mario.battleship.data.ship.BattleShipMapMedium
import com.mario.battleship.data.ship.BoatStatus
import com.mario.battleship.data.ship.IBattleShipMap
import com.mario.battleship.ui.settings.Difficulty
import com.mario.battleship.ui.settings.SettingsData
import com.mario.battleship.ui.settings.SettingsData.attempts
import com.mario.battleship.ui.theme.BattleshipTheme
import com.mario.battleship.ui.theme.errorContainerLightMediumContrast
import com.mario.battleship.ui.theme.inversePrimaryDarkMediumContrast
import com.mario.battleship.ui.theme.inversePrimaryLight
import com.mario.battleship.ui.theme.inverseSurfaceLight
import com.mario.battleship.ui.theme.scrimLight

data class Cell(val row: Int, val col: Int)

@Composable
fun BattleGroundScreen(onBack: () -> Unit) {
    val battleShipMap = when (SettingsData.difficulty.value) {
        Difficulty.EASY -> {
            BattleShipMapEasy(
                attempts = attempts.value
            )
        }
        Difficulty.MEDIUM -> BattleShipMapMedium(
            attempts = attempts.value
        )
        Difficulty.HARD -> {
            BattleShipMapHard(
                attempts = attempts.value
            )
        }
    }

    AutoSquareGrid(battleShipMap = battleShipMap, onBack = onBack)
}

@Composable
fun AutoSquareGrid(
    battleShipMap: IBattleShipMap,
    onBack: () -> Unit
) {
    var map by remember { mutableStateOf(battleShipMap.matrix)  }
    var attempts by remember { mutableIntStateOf(battleShipMap.attempts) }
    var victory by remember { mutableStateOf(false) }
    var defeat by remember { mutableStateOf(false) }
    val mapCoordinates = remember {
        mutableStateListOf<Int>().apply {
            repeat(battleShipMap.gridSize) { add(0) }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        when {
            defeat -> FinishedGame(
                modifier = Modifier.weight(0.8f),
                text = "GAME OVER!",
                containerColor = errorContainerLightMediumContrast
            )

            victory -> FinishedGame(
                modifier = Modifier.weight(0.8f),
                text = "YOU WON!",
                containerColor = inversePrimaryDarkMediumContrast
            )

            else -> MapGrid(
                modifier = Modifier.weight(0.8f),
                map = map,
                battleShipMap = battleShipMap,
                mapCoordinates = mapCoordinates,
                gameVictory = { victory = true },
                decreaseAttempts = {
                    attempts--
                    if (attempts == 0) defeat = true
                }
            )
        }

        Controls(
            Modifier.weight(0.2f),
            battleShipMap = battleShipMap,
            attempts = attempts,
            resetGame = {
                battleShipMap.generateMap()
                attempts = battleShipMap.attempts
                mapCoordinates.replaceAll { 0 }
                map = battleShipMap.matrix
                victory = false
                defeat = false
            },
            onBack = onBack
        ) { updatedList ->
        }
    }
}

@Composable
private fun MapGrid(
    modifier: Modifier,
    map: Array<IntArray>,
    battleShipMap: IBattleShipMap,
    mapCoordinates: SnapshotStateList<Int>,
    decreaseAttempts: () -> Unit,
    gameVictory: () -> Unit
) {
    var boatCoordinates by remember { mutableStateOf(battleShipMap.getBoatCoordinates()) }

    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Adaptive(minSize = 60.dp),
        contentPadding = PaddingValues(8.dp),
        verticalArrangement = Arrangement.Center
    ) {
        items(battleShipMap.gridSize) { index ->
            val cols = map.firstOrNull()?.size ?: 0
            val gridCords = Cell(index / cols, index % cols)
            val mapValue = map[gridCords.row][gridCords.col]

            if (battleShipMap.isCoordinateSunken(gridCords, boatCoordinates)) {
                BoatSquare(getDrawableResource(mapValue))
            } else {
                SquareItem(
                    coordinate = index,
                    mapCoordinates = mapCoordinates,
                    mapValue = mapValue,
                    sunkBoat = {
                       boatCoordinates = sinkBoatCoordinate(
                            boats = boatCoordinates,
                            hitCell = gridCords
                        )
                        if (boatCoordinates.all { it.sunken }) {
                            gameVictory()
                        }
                        Log.d("", "Mario: New value: $boatCoordinates")
                    },
                    hitWaterOnChange = {
                        mapCoordinates[index] = 1
                        decreaseAttempts()
                    },
                )
            }
        }
    }

}

@Composable
fun FinishedGame(modifier: Modifier, containerColor: Color, text: String) {
    Row(modifier = modifier
        .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .background(color = containerColor)
                .size(300.dp, 50.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = MaterialTheme.typography.titleLarge,
                color = scrimLight
            )
        }
    }

}
@Composable
fun SquareItem(
    coordinate: Int,
    mapCoordinates: SnapshotStateList<Int>,
    mapValue: Int,
    hitWaterOnChange: () -> Unit,
    sunkBoat: () -> Unit
) {
    val color = if (mapCoordinates[coordinate] == 1) { inversePrimaryLight } else { inverseSurfaceLight }

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .background(color, RoundedCornerShape(8.dp))
            .clickable {
                if (mapValue != 0) {
                    Log.d("", "Mario: New value: ${mapValue}")
                    sunkBoat()
                } else {
                    hitWaterOnChange()
                }
            },
        contentAlignment = Alignment.Center
    ) {}
}

@Composable
fun BoatSquare(
    @DrawableRes boatRes: Int
) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .background(Color.Transparent),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = boatRes),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Fit
        )
    }
}

@Composable
fun Controls(
    modifier: Modifier,
    battleShipMap: IBattleShipMap,
    attempts: Int,
    onBack: () -> Unit,
    resetGame: () -> Unit,
    updateBoatCoordinates: (List<BoatStatus>) -> Unit
) {
    Column(modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
        ) {
        Text(
            text = "Number Of Active Boats: ${battleShipMap.boatsGenerated}",
            style = MaterialTheme.typography.labelLarge
        )
        Text(
            text = "Number Of Remaining Shots: $attempts",
            style = MaterialTheme.typography.labelLarge
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(onClick = {}) {
                Text("Give Up")
            }
            Spacer(modifier = Modifier.width(5.dp))
            Button(
                onClick = {
                    updateBoatCoordinates(battleShipMap.getBoatCoordinates())
                    resetGame()
                }
            ) {
                Text(
                    text = "Reset Game",
                    style = MaterialTheme.typography.labelSmall
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            Button(onClick = { onBack() }) {
                Text(
                    text = "Quit Game",
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
    }
}

fun sinkBoatCoordinate(
    boats: List<BoatStatus>,
    hitCell: Cell
): List<BoatStatus> {
    return boats.map { boat ->
        Log.d("", "Sunken boat: $boat")
        if (boat.coordinate.contains(hitCell)) {

            val updatedSunkenCoordinates = boat.sunkenCoordinates.map { pair ->
                if (pair.first == hitCell) pair.first to 1 else pair
            }.toMutableList()

            Log.d("", "Sunken boat: $updatedSunkenCoordinates")

            boat.copy(
                sunkenCoordinates = updatedSunkenCoordinates,
                sunken = updatedSunkenCoordinates.all { it.second == 1 }
            )
        } else {
            boat
        }
    }
}


private fun getDrawableResource(value: Int): Int {
    return when (value) {
        1 -> R.drawable.boat_horizontal_left
        2 -> R.drawable.boat_horizontal_connector
        3 -> R.drawable.boat_horizontal_right
        4 -> R.drawable.boat_vertical_top
        5 -> R.drawable.boat_vertical_connector
        else -> R.drawable.boat_vertical_bottom
    }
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
