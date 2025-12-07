package com.mario.battleship.data.ship

import com.mario.battleship.ui.settings.Difficulty
import kotlin.collections.indexOfFirst
import kotlin.collections.toMutableList

interface IBattleShipMap {
    val nbBoats: Int
    var boatsSunk: Int
    val gridSize: Int

    var attempts: Int

    fun getBoatCoordinates(): List<BoatStatus>
    fun generateMap()

    fun validateBoatCoordinate(coordinate: Int, boatStatus: List<BoatStatus>): Boolean {
        val boatCoordinate = boatStatus.firstOrNull { it.coordinate == coordinate }

        return boatCoordinate?.sunken == true
    }

    fun validateVictory(): Boolean {
        return (nbBoats - (boatsSunk + 1) == 0)
    }

    fun sunkShip(
        coordinate: Int,
        boatCoordinates: List<BoatStatus>,
        updateBoatCoordinates: (List<BoatStatus>) -> Unit
    ): Boolean {
        val index = boatCoordinates.indexOfFirst { it.coordinate == coordinate }
        if (index != -1) {
            val newList = boatCoordinates.toMutableList().also {
                it[index] = it[index].copy(sunken = true)
            }
            updateBoatCoordinates(newList)
            boatsSunk++
            return true
        }
        return false
    }
}