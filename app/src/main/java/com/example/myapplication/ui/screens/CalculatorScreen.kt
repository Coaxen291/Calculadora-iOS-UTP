package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.components.CalculatorButton
import com.example.myapplication.viewmodel.CalculatorAction
import com.example.myapplication.viewmodel.CalculatorViewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel,
    onNavigateToHistory: () -> Unit
) {
    val displayText = viewModel.displayText.value
    val operationText = viewModel.operationText.value

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            IconButton(onClick = onNavigateToHistory) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = "History",
                    tint = Color.White
                )
            }
        }
        
        Text(
            text = operationText,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth(),
            fontWeight = FontWeight.Light,
            fontSize = 24.sp,
            color = Color.Gray,
            maxLines = 1
        )
        
        Text(
            text = displayText,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 24.dp),
            fontWeight = FontWeight.Light,
            fontSize = 80.sp,
            color = Color.White,
            maxLines = 1
        )

        val buttonSpacing = 8.dp

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(buttonSpacing)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(
                    symbol = "AC",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color.LightGray,
                    textColor = Color.Black,
                    onClick = { viewModel.onAction(CalculatorAction.Clear) }
                )
                CalculatorButton(
                    symbol = "+/-",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color.LightGray,
                    textColor = Color.Black,
                    onClick = { viewModel.onAction(CalculatorAction.ToggleSign) }
                )
                CalculatorButton(
                    symbol = "%",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color.LightGray,
                    textColor = Color.Black,
                    onClick = { viewModel.onAction(CalculatorAction.Percentage) }
                )
                CalculatorButton(
                    symbol = "÷",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color(0xFFFF9F0A),
                    onClick = { viewModel.onAction(CalculatorAction.Operation("÷")) }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(
                    symbol = "7",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(7)) }
                )
                CalculatorButton(
                    symbol = "8",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(8)) }
                )
                CalculatorButton(
                    symbol = "9",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(9)) }
                )
                CalculatorButton(
                    symbol = "×",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color(0xFFFF9F0A),
                    onClick = { viewModel.onAction(CalculatorAction.Operation("×")) }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(
                    symbol = "4",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(4)) }
                )
                CalculatorButton(
                    symbol = "5",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(5)) }
                )
                CalculatorButton(
                    symbol = "6",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(6)) }
                )
                CalculatorButton(
                    symbol = "-",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color(0xFFFF9F0A),
                    onClick = { viewModel.onAction(CalculatorAction.Operation("-")) }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(
                    symbol = "1",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(1)) }
                )
                CalculatorButton(
                    symbol = "2",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(2)) }
                )
                CalculatorButton(
                    symbol = "3",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(3)) }
                )
                CalculatorButton(
                    symbol = "+",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color(0xFFFF9F0A),
                    onClick = { viewModel.onAction(CalculatorAction.Operation("+")) }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(buttonSpacing)
            ) {
                CalculatorButton(
                    symbol = "0",
                    modifier = Modifier.weight(2.1f).aspectRatio(2f),
                    onClick = { viewModel.onAction(CalculatorAction.Number(0)) }
                )
                CalculatorButton(
                    symbol = ".",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    onClick = { viewModel.onAction(CalculatorAction.Decimal) }
                )
                CalculatorButton(
                    symbol = "=",
                    modifier = Modifier.weight(1f).aspectRatio(1f),
                    color = Color(0xFFFF9F0A),
                    onClick = { viewModel.onAction(CalculatorAction.Calculate) }
                )
            }
        }
    }
}
