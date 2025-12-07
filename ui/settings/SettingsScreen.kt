package com.mario.battleship.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mario.battleship.R
import com.mario.battleship.ui.components.ArcadeButton
import com.mario.battleship.ui.theme.errorContainerLightMediumContrast
import com.mario.battleship.ui.theme.inversePrimaryLight
import com.mario.battleship.ui.theme.onTertiaryLight
import kotlinx.coroutines.delay

data class SettingData<T>(
    val description: SettingType,
    val settingValue: T,
    val maxAmount: Int,
    val onValueChange: (T) -> Unit,
)

@Composable
fun SettingsScreen(
    modifier: Modifier = Modifier,
    onBackButtonClick: () -> Unit
) {
    var errorMessage by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }
    var attempts by remember { mutableIntStateOf(SettingsData.attempts.value) }
    var nbBoats by remember { mutableIntStateOf(SettingsData.numberBoats.value) }
    var difficulty by remember { mutableStateOf(SettingsData.difficulty.value) }

    val attemptsData = SettingData(SettingType.ATTEMPTS, attempts, 30) { attempts = it }
    val nbBoatsData = SettingData(SettingType.NUMBER_BOATS, nbBoats, 10) { nbBoats = it }
    val difficultyData = SettingData(SettingType.DIFFICULTY, difficulty, 0) { difficulty = it }

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .paint(
                    painter = painterResource(id = R.drawable.black_boat),
                    contentScale = ContentScale.FillBounds
                )
                .padding(50.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            SettingRow(
                name = attemptsData.description,
                value = attemptsData.settingValue,
                maxAmount = attemptsData.maxAmount,
                onValueChange = attemptsData.onValueChange,
                onError = { msg ->
                    if (!showError) {
                        errorMessage = msg
                        showError = true
                    }
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
            SettingRow(
                name = nbBoatsData.description,
                value = nbBoatsData.settingValue,
                maxAmount = nbBoatsData.maxAmount,
                onValueChange = nbBoatsData.onValueChange,
                onError = { msg ->
                    if (!showError) {
                        errorMessage = msg
                        showError = true
                    }
                }
            )
            Spacer(modifier = Modifier.height(10.dp))
            SettingRowDifficulty(
                name = difficultyData.description,
                value = difficultyData.settingValue,
                onValueChange = { newDifficulty ->
                    difficultyData.onValueChange(newDifficulty)
                }
            )

            Spacer(modifier = Modifier.height(30.dp))
            ArcadeButton("Apply Settings") {
                SettingsData.applySettings(
                    attemptsSet = attempts,
                    nbBoatsSet = nbBoats,
                    difficultySet = difficulty
                )
                onBackButtonClick()
            }
        }

        ErrorPopupToast(
            errorMessage = errorMessage,
            show = showError,
            onDismiss = { showError = false }
        )
    }
}

@Composable
fun SettingRow(
    name: SettingType,
    value: Int,
    maxAmount: Int,
    onValueChange: (Int) -> Unit,
    onError: (String) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = name.name,
            style = MaterialTheme.typography.labelSmall,
            color = inversePrimaryLight
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Button(
                onClick = {
                    if (value > 1) {
                        onValueChange(value - 1)
                    } else {
                        onError("Minimum setting value reached...")
                    }
                },
                modifier = Modifier.size(28.dp),
                contentPadding = PaddingValues(0.dp)
            ) { Text("-") }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = value.toString(),
                fontSize = 18.sp,
                style = MaterialTheme.typography.labelSmall,
                color = inversePrimaryLight,
                modifier = Modifier.width(30.dp),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = {
                    if (value < maxAmount) {
                        onValueChange(value + 1)
                    } else {
                        onError("Maximum setting value reached...")
                    }
                },
                modifier = Modifier.size(28.dp),
                contentPadding = PaddingValues(0.dp)
            ) { Text("+") }
        }
    }
}

@Composable
fun SettingRowDifficulty(
    name: SettingType,
    value: Difficulty,
    onValueChange: (Difficulty) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }


    Box {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = name.name,
                style = MaterialTheme.typography.labelSmall,
                color = inversePrimaryLight
            )

            ArcadeButton(
                modifier = Modifier.padding(end = 5.dp),
                text = value.name,
                buttonSize = Size(100f, 20f)
            ) {
                expanded = true
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            Difficulty.entries.forEach { difficulty ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = difficulty.name,
                            color = inversePrimaryLight
                        )
                    },
                    onClick = {
                        expanded = false
                        onValueChange(difficulty)
                    }
                )
            }
        }
    }
}



@Composable
fun ErrorPopupToast(
    errorMessage: String,
    show: Boolean,
    onDismiss: () -> Unit
) {
    if (show) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 60.dp),
            contentAlignment = Alignment.BottomCenter
        ) {
            Box(
                modifier = Modifier
                    .wrapContentWidth()
                    .background(
                        color = errorContainerLightMediumContrast,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Text(
                    text = errorMessage,
                    color = onTertiaryLight,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        LaunchedEffect(errorMessage) {
            delay(1000)
            onDismiss()
        }
    }
}
