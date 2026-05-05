package com.elijah.elijahapp.ui.theme.screens.Calc

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.elijah.elijahapp.ui.theme.NewBlue
import com.elijah.elijahapp.ui.theme.NewBrown
import com.elijah.elijahapp.ui.theme.NewGrey

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Calculatorscreen(modifier: Modifier = Modifier, navController: NavHostController) {
    var firstNum by remember { mutableStateOf("") }
    var secondNum by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("0") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calculator", color = NewBlue) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = NewBrown),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "back",
                            tint = NewBlue
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(color = NewGrey)
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Result: $result",
                color = Color.Black,
                fontSize = 35.sp,
                fontFamily = FontFamily.Monospace
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = firstNum,
                onValueChange = { firstNum = it },
                label = { Text("Enter First Number", fontFamily = FontFamily.Monospace) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )

            OutlinedTextField(
                value = secondNum,
                onValueChange = { secondNum = it },
                label = { Text("Enter Second Number", fontFamily = FontFamily.Monospace) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        val n1 = firstNum.toDoubleOrNull() ?: 0.0
                        val n2 = secondNum.toDoubleOrNull() ?: 0.0
                        result = (n1 + n2).toString()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text("Add", color = Color.White)
                }

                Button(
                    onClick = {
                        val n1 = firstNum.toDoubleOrNull() ?: 0.0
                        val n2 = secondNum.toDoubleOrNull() ?: 0.0
                        result = (n1 - n2).toString()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text("Sub", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        val n1 = firstNum.toDoubleOrNull() ?: 0.0
                        val n2 = secondNum.toDoubleOrNull() ?: 0.0
                        result = (n1 * n2).toString()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text("Mult", color = Color.White)
                }

                Button(
                    onClick = {
                        val n1 = firstNum.toDoubleOrNull() ?: 0.0
                        val n2 = secondNum.toDoubleOrNull() ?: 0.0
                        result = if (n2 != 0.0) (n1 / n2).toString() else "Error"
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
                ) {
                    Text("Div", color = Color.White)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorscreenPreview() {
    Calculatorscreen(navController = rememberNavController())
}
