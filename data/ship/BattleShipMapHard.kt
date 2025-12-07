package com.mario.battleship.data.ship

import com.mario.battleship.ui.settings.Difficulty
import kotlin.random.Random


class BattleShipMapHard(
    override val nbBoats: Int,
    override var boatsSunk: Int = 0,
    override val gridSize: Int  = 60,
    override var attempts: Int
) : IBattleShipMap {
    private val boatCoordinates = mutableListOf<BoatStatus>()
    override fun getBoatCoordinates(): List<BoatStatus> = boatCoordinates

    init {
        generateMap()
    }

    override fun generateMap() {
        val used = mutableSetOf<Int>()

        while (used.size < nbBoats) {
            val tile = Random.nextInt(1, 41)
            used.add(tile)
        }

        boatCoordinates.clear()
        used.forEach { value ->
            boatCoordinates.add(BoatStatus(value)) // example
        }
        boatsSunk = 0
    }
}
