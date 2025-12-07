package com.mario.battleship.ui.settings

enum class SettingType {
    ATTEMPTS,
    NUMBER_BOATS,
    DIFFICULTY,
}

enum class Difficulty {
    HARD,
    MEDIUM,
    EASY,
}

data class Setting<T>(
    val description: SettingType,
    var value: T
)

object SettingsData {
    val attempts = Setting(SettingType.ATTEMPTS,10)
    val numberBoats = Setting(SettingType.NUMBER_BOATS,10)
    val difficulty = Setting(SettingType.NUMBER_BOATS, Difficulty.MEDIUM)

    fun applySettings(attemptsSet: Int, nbBoatsSet: Int, difficultySet: Difficulty) {
        attempts.value = attemptsSet
        numberBoats.value = nbBoatsSet
        difficulty.value = difficultySet
    }
}
