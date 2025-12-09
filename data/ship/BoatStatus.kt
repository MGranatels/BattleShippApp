package com.mario.battleship.data.ship

import com.mario.battleship.ui.battlegrounds.Cell

data class BoatStatus(
    val coordinate: MutableList<Cell> = mutableListOf(),
    var sunken: Boolean = false,
    val sunkenCoordinates: MutableList<Pair<Cell, Int>> = mutableListOf()
)
