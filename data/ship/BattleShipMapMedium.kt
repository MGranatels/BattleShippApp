package com.mario.battleship.data.ship

import android.util.Log
import com.mario.battleship.ui.battlegrounds.Cell

class BattleShipMapMedium(
    override var nbBoats: Int = 4,
    override var boatsGenerated: Int = 0,
    override val gridSize: Int = 30,
    override var attempts: Int,
    override var matrix: Array<IntArray> = Array(5) { IntArray(6) }
) : IBattleShipMap {
    private var boatCoordinates = mutableListOf<BoatStatus>()
    override fun getBoatCoordinates(): List<BoatStatus> = boatCoordinates

    init {
        generateMap()
    }

    override fun generateMap() {
        boatCoordinates.clear()
        matrix = Array(5) { IntArray(6) }
        for (i in 1..nbBoats) {
            val boatStatus = generateBoat(Cell(3, 4))
            if (boatStatus != null) {
                boatCoordinates.add(boatStatus)
            }
        }
        Log.d("Nb","Nb boats: $nbBoats")
        boatsGenerated = boatCoordinates.size
        Log.d("Nb","Nb boats generated: $boatsGenerated")
    }


    enum class BoatType {
        HORIZONTAL,
        VERTICAL,
        SQUARE
    }
}
