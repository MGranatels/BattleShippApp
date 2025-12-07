package com.mario.battleship.data.ship

import com.mario.battleship.ui.settings.Difficulty
import kotlin.random.Random

class BattleShipMapMedium(
    override val nbBoats: Int,
    override var boatsSunk: Int,
    override val gridSize: Int = 30,
    override var attempts: Int
) : IBattleShipMap {
    private val boatCoordinates = mutableListOf<BoatStatus>()
    override fun getBoatCoordinates(): List<BoatStatus> = boatCoordinates

    init {
        generateMap()
    }

    override fun generateMap() {
        val used = mutableSetOf<Int>()
        val rows = 5
        val cols = 6
        val matrix = Array(rows) { DoubleArray(cols) }
        val boatType = BoatType.HORIZONTAL

        while (used.size < nbBoats) {
            val tile = Random.nextInt(1, 31)
            used.add(tile)
        }

        boatCoordinates.clear()
        used.forEach { value ->
            boatCoordinates.add(BoatStatus(value)) // example
        }
        boatsSunk = 0
    }

    private fun getRandomBoat(): BoatType {
        val tile = Random.nextInt(1, 4)
        return when(tile) {
            1 -> BoatType.HORIZONTAL
            2 -> BoatType.VERTICAL
            else -> BoatType.SQUARE
        }
    }

    enum class BoatType {
        HORIZONTAL,
        VERTICAL,
        SQUARE
    }
}
