package com.mario.battleship.data.ship

data class BoatStatus(
    val coordinate: Int,
    var sunken: Boolean = false
)
