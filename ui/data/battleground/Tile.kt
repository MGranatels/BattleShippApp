package com.mario.battleship.ui.data.battleground

import com.mario.battleship.data.ship.IBattleShipMap

data class Tile(
    var boat: IBattleShipMap? = null,
    var partIndex: Int = -1  // 0 = first tile, 1 = middle, etc.
)
