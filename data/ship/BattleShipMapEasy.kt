package com.mario.battleship.data.ship

import android.util.Log
import android.util.Log.i
import com.mario.battleship.ui.battlegrounds.Cell
import com.mario.battleship.ui.settings.Difficulty
import kotlin.random.Random

class BattleShipMapEasy(
    override var nbBoats: Int = 2,
    override var boatsGenerated: Int = 0,
    override val gridSize: Int = 18,
    override var attempts: Int,
    override var matrix: Array<IntArray> = Array(3) { IntArray(6) }
) : IBattleShipMap {
    private var boatCoordinates = mutableListOf<BoatStatus>()
    override fun getBoatCoordinates(): List<BoatStatus> = boatCoordinates

    init {
        generateMap()
    }

    override fun generateMap() {
        matrix = Array(3) { IntArray(6) }
        boatCoordinates.clear()
        for (i in 1..nbBoats) {
            val boatStatus = generateBoat(Cell(1, 4))
            if (boatStatus != null) {
                boatCoordinates.add(boatStatus)
            }
        }
        Log.d("Nb","Nb boats: $nbBoats")
        boatsGenerated = boatCoordinates.size
        Log.d("Nb","Nb boats generated: $boatsGenerated")
    }
}
