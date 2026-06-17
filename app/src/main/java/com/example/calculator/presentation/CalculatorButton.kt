package com.example.calculator.presentation

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun CalculatorButton(
    text: String,
    onClick: () -> Unit
) {

    val containerColor = when (text) {
        "%", "/", "-", "+", "x", "C" ->
            MaterialTheme.colorScheme.primary

        "D" ->
            Color(0xDAC70404)

        "=" ->
            Color(0xEE107A14)

        else ->
            MaterialTheme.colorScheme.secondary
    }

    val contentColor = when (text) {
        "C", "D", "%", "/", "-", "+", "x", "=" ->
            MaterialTheme.colorScheme.onPrimary

        else ->
            MaterialTheme.colorScheme.onSecondary
    }



    Button(
        onClick = onClick,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 5.dp
        ),
        modifier = Modifier.size(85.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.displaySmall.copy(
                fontWeight = FontWeight.ExtraBold
            ),
            textAlign = TextAlign.Center
        )
    }
}