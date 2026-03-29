package com.example.myapplication.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.HistoryItem

class CalculatorViewModel : ViewModel() {

    private val _displayText = mutableStateOf("0")
    val displayText: State<String> = _displayText

    private val _operationText = mutableStateOf("")
    val operationText: State<String> = _operationText

    private val _history = mutableStateListOf<HistoryItem>()
    val history: List<HistoryItem> = _history

    private var operand1: Double? = null
    private var pendingOperation: String? = null
    private var isNewOp = true

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> enterNumber(action.number)
            is CalculatorAction.Decimal -> enterDecimal()
            is CalculatorAction.Clear -> clear()
            is CalculatorAction.Operation -> performOperation(action.operation)
            is CalculatorAction.Calculate -> calculateResult()
            is CalculatorAction.Percentage -> performPercentage()
            is CalculatorAction.ToggleSign -> toggleSign()
        }
    }

    private fun enterNumber(number: Int) {
        if (isNewOp) {
            _displayText.value = number.toString()
            isNewOp = false
        } else {
            if (_displayText.value == "0") {
                _displayText.value = number.toString()
            } else {
                _displayText.value += number.toString()
            }
        }
    }

    private fun enterDecimal() {
        if (isNewOp) {
            _displayText.value = "0."
            isNewOp = false
        } else if (!_displayText.value.contains(".")) {
            _displayText.value += "."
        }
    }

    private fun clear() {
        _displayText.value = "0"
        _operationText.value = ""
        operand1 = null
        pendingOperation = null
        isNewOp = true
    }

    private fun performOperation(op: String) {
        val currentVal = _displayText.value.toDoubleOrNull() ?: return
        if (operand1 != null && pendingOperation != null && !isNewOp) {
            calculateResult(nextOp = op)
        } else {
            operand1 = currentVal
            pendingOperation = op
            _operationText.value = "${formatNumber(operand1!!)} $op"
            isNewOp = true
        }
    }

    private fun calculateResult(nextOp: String? = null) {
        val currentVal = _displayText.value.toDoubleOrNull() ?: return
        val op1 = operand1 ?: return
        val op = pendingOperation ?: return

        val result = when (op) {
            "+" -> op1 + currentVal
            "-" -> op1 - currentVal
            "×" -> op1 * currentVal
            "÷" -> if (currentVal != 0.0) op1 / currentVal else Double.NaN
            else -> currentVal
        }

        val resultStr = if (result.isNaN()) "Error" else formatNumber(result)
        val fullOp = "${formatNumber(op1)} $op ${formatNumber(currentVal)} ="
        
        _history.add(0, HistoryItem(fullOp, resultStr))
        
        _displayText.value = resultStr
        
        if (nextOp != null) {
            operand1 = result
            pendingOperation = nextOp
            _operationText.value = "$resultStr $nextOp"
        } else {
            operand1 = null
            pendingOperation = null
            _operationText.value = ""
        }
        isNewOp = true
    }

    private fun performPercentage() {
        val currentVal = _displayText.value.toDoubleOrNull() ?: return
        val result = currentVal / 100
        _displayText.value = formatNumber(result)
    }

    private fun toggleSign() {
        val currentVal = _displayText.value.toDoubleOrNull() ?: return
        if (currentVal != 0.0) {
            _displayText.value = formatNumber(currentVal * -1)
        }
    }

    private fun formatNumber(number: Double): String {
        return if (number == number.toLong().toDouble()) {
            number.toLong().toString()
        } else {
            number.toString()
        }
    }
}

sealed class CalculatorAction {
    data class Number(val number: Int) : CalculatorAction()
    data object Clear : CalculatorAction()
    data object Decimal : CalculatorAction()
    data object Calculate : CalculatorAction()
    data class Operation(val operation: String) : CalculatorAction()
    data object Percentage : CalculatorAction()
    data object ToggleSign : CalculatorAction()
}
