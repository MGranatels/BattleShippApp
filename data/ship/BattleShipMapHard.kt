package com.mario.battleship.data.ship

import android.util.Log
import com.mario.battleship.ui.battlegrounds.Cell


class BattleShipMapHard(
    override var nbBoats: Int = 6,
    override var boatsGenerated: Int = 0,
    override val gridSize: Int  = 60,
    override var attempts: Int,
    override var matrix: Array<IntArray> = Array(10) { IntArray(6) }
) : IBattleShipMap {
    private var boatCoordinates = mutableListOf<BoatStatus>()
    override fun getBoatCoordinates(): List<BoatStatus> = boatCoordinates

    init {
        generateMap()
    }

    override fun generateMap() {
        boatCoordinates.clear()
        matrix = Array(10) { IntArray(6) }

        for (i in 1..nbBoats) {
            val boatStatus = generateBoat(Cell(8, 4))
            if (boatStatus != null) {
                boatCoordinates.add(boatStatus)
            }
        }
        Log.d("Nb","Nb boats: $nbBoats")
        boatsGenerated = boatCoordinates.size
        Log.d("Nb","Nb boats generated: $boatsGenerated")
    }

}
