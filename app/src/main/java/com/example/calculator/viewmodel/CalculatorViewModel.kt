package com.example.calculator.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorViewModel : ViewModel() {

    private val _state = MutableStateFlow(CalculatorState())
    val state = _state.asStateFlow()

    fun onAction(action: CalculatorAction) {
        when (action) {

            is CalculatorAction.Number ->
                appendNumber(action.value)

            is CalculatorAction.Operator ->
                appendOperator(action.value)

            CalculatorAction.Decimal ->
                appendDecimal()

            CalculatorAction.Clear ->
                clear()

            CalculatorAction.Delete ->
                deleteLast()

            CalculatorAction.Calculate ->
                calculate()
        }
    }

    private fun appendNumber(number: String) {

        _state.update { currentState ->
            currentState.copy(
                expression = currentState.expression + number
            )
        }
    }

    private fun appendOperator(operator: String) {

        val expression = _state.value.expression

        if (expression.isEmpty()) return

        val lastChar = expression.last()

        if (lastChar in listOf('+', '-', 'x', '/', '%')) return

        _state.update { currentState ->
            currentState.copy(
                expression = currentState.expression + operator
            )
        }
    }

    private fun appendDecimal() {

        val expression = _state.value.expression

        if (expression.isEmpty()) {

            _state.update { currentState ->
                currentState.copy(
                    expression = "0."
                )
            }
            return
        }

        val currentNumber = expression
            .split("+", "-", "x", "/", "%")
            .last()

        if (currentNumber.contains(".")) return

        _state.update { currentState ->
            currentState.copy(
                expression = currentState.expression + "."
            )
        }
    }

    private fun clear() {
        _state.value = CalculatorState()
    }

    private fun deleteLast() {

        val expression = _state.value.expression

        if (expression.isEmpty()) return

        _state.update { currentState ->
            currentState.copy(
                expression = currentState.expression.dropLast(1)
            )
        }
    }

    private fun calculate() {

        val expression = _state.value.expression

        if (expression.isBlank()) return

        try {

            val result = ExpressionBuilder(
                expression.replace("x", "*")
            )
                .build()
                .evaluate()

            _state.update { currentState ->
                currentState.copy(
                    result = formatResult(result)
                )
            }

        } catch (e: Exception) {

            _state.update { currentState ->
                currentState.copy(
                    result = "Error"
                )
            }
        }
    }

    private fun formatResult(result: Double): String {

        return if (result % 1 == 0.0) {
            result.toLong().toString()
        } else {
            result.toString()
        }
    }
}

data class CalculatorState(
    val expression: String = "",
    val result: String = ""
)

sealed class CalculatorAction {

    data class Number(val value: String) : CalculatorAction()

    data class Operator(val value: String) : CalculatorAction()

    data object Decimal : CalculatorAction()

    data object Clear : CalculatorAction()

    data object Delete : CalculatorAction()

    data object Calculate : CalculatorAction()
}