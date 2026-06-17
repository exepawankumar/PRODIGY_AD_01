package com.example.calculator.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculator.viewmodel.CalculatorAction
import com.example.calculator.viewmodel.CalculatorViewModel


@Preview(showBackground = true)
@Composable
fun CalculatorScreen(
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = viewModel()
) {

    val state by viewModel.state.collectAsState()


    val button = listOf(
        listOf("C", "/"),
        listOf("7", "8", "9", "x"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("D", "0", ".", "=")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 10.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 30.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            //Arithmetic Expression
            Text(
                text = state.expression,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )

            //Display Box
            Text(
                text = state.result,
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp),thickness = 1.dp, color = Color.Gray )
        //Button GridLayout

        button.forEach { row ->

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 5.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                row.forEach { items ->

                    CalculatorButton(
                        text = items,
                        onClick = {
                            when (items) {

                                "C" -> {
                                    viewModel.onAction(
                                        CalculatorAction.Clear
                                    )
                                }

                                "D" -> {
                                    viewModel.onAction(
                                        CalculatorAction.Delete
                                    )
                                }

                                "=" -> {
                                    viewModel.onAction(
                                        CalculatorAction.Calculate
                                    )
                                }

                                "." -> {
                                    viewModel.onAction(
                                        CalculatorAction.Decimal
                                    )
                                }

                                "+", "-", "x", "/" -> {
                                    viewModel.onAction(
                                        CalculatorAction.Operator(items)
                                    )
                                }

                                else -> {
                                    viewModel.onAction(
                                        CalculatorAction.Number(items)
                                    )
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}