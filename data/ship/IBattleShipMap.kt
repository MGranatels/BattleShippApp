package com.mario.battleship.data.ship

interface IBattleShipMap {
    var nbBoats: Int

    val gridSize: Int

    fun generateMap()
}
