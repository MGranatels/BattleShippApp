package com.mario.battleship.data.ship

import android.util.Log
import com.mario.battleship.data.ship.BattleShipMapMedium.BoatType
import com.mario.battleship.ui.battlegrounds.Cell
import kotlin.random.Random

interface IBattleShipMap {
    var nbBoats: Int
    var boatsGenerated: Int
    val gridSize: Int

    var attempts: Int

    val matrix: Array<IntArray>

    fun getBoatCoordinates(): List<BoatStatus>
    fun generateMap()

    fun validateVictory(): Boolean {
        return (nbBoats - (boatsGenerated + 1) == 0)
    }

    fun verifyIfBoatIsHit(hitCell: Cell, boatFound: BoatStatus?): Boolean {
        if (boatFound == null) return false

        val index = boatFound.sunkenCoordinates.indexOfFirst { it.first == hitCell }
        if (index == -1) return false

        val (cell, _) = boatFound.sunkenCoordinates[index]
        boatFound.sunkenCoordinates[index] = cell to 1

        boatFound.sunken = boatFound.sunkenCoordinates.all { it.second == 1 }

        return true
    }

    fun isCoordinateSunken(cell: Cell, boats: List<BoatStatus>): Boolean {
        val boat = boats.firstOrNull { it.coordinate.contains(cell) } ?: return false
        return boat.sunkenCoordinates.any { it.first == cell && it.second == 1 }
    }

    private fun getRandomBoat(): BoatType {
        val tile = Random.nextInt(1, 4)
        return when(tile) {
            1 -> BoatType.HORIZONTAL
            2 -> BoatType.VERTICAL
            else -> BoatType.SQUARE
        }
    }

    fun generateBoat(cell: Cell): BoatStatus? {
        val tile = Random.nextInt(1, 4)
        return when(tile) {
            1 -> generateHorizontalBoat(cell)
            else -> generateVerticalBoat(cell)
        }
    }

    fun generateHorizontalBoat(cell: Cell): BoatStatus? {
        var validator = true
        var attempts = 40
        val boatStatus = BoatStatus()

        while (validator) {
            val x = Random.nextInt(0, cell.row)
            val y = Random.nextInt(0, cell.col)

            if (validateHorizontalBoat(matrix, x, y)) {
                for (i in 0..2) {
                    boatStatus.coordinate.add(Cell(x, y + i))
                    boatStatus.sunkenCoordinates.add(Cell(x, y + i) to 0)
                    matrix[x][y + i] = 1 + i
                }
                validator = false
            } else {
                if (attempts-- == 0) return null
            }
        }
        return boatStatus
    }

    fun generateVerticalBoat(cell: Cell): BoatStatus? {
        var validator = true
        var attempts = 40
        val boatStatus = BoatStatus()

        while (validator) {
            val x = Random.nextInt(0, cell.row)
            val y = Random.nextInt(0, cell.col)
            Log.d("Mario:", "CHECKING: x = $x, y = $y")

            if (validateVerticalBoat(matrix, x, y)) {
                for (i in 0..2) {
                    boatStatus.coordinate.add(Cell(x + i, y))
                    boatStatus.sunkenCoordinates.add(Cell(x + i, y) to 0)
                    matrix[x + i][y] = 4 + i
                }
                validator = false
            } else {
                if (attempts-- == 0) return null
            }
        }
        return boatStatus
    }

    private fun validateHorizontalBoat(matrix: Array<IntArray>, x: Int, y: Int): Boolean {
        for (i in 0..2) {
            if (matrix[x][y + i] != 0) {
                return false
            }
        }
        return true
    }

    private fun validateVerticalBoat(matrix: Array<IntArray>, x: Int, y: Int): Boolean {
        for (i in 0..2) {
            if (matrix[x + i][y] != 0) {
                return false
            }
        }
        return true
    }

}