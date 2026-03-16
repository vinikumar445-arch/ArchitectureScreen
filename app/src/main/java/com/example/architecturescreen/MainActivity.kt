package com.example.ArchitectureScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Surface
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    private val countState = mutableIntStateOf(0)

    val count: Int
        get() = countState.intValue

    fun increment() {
        countState.intValue++
    }

    fun decrement() {
        if (countState.intValue > 0) {
            countState.intValue--
        }
    }

    fun reset() {
        countState.intValue = 0
    }
}

@Composable
fun ArchitectureScreen() {

    val viewModel = remember { CounterViewModel() }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {

            Text(
                text = "ViewModel Architecture",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = viewModel.count.toString(),
                fontSize = 80.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(40.dp))

            Row {

                Button(
                    onClick = { viewModel.decrement() },
                    modifier = Modifier.size(64.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary
                    )
                ) {
                    Text("-", fontSize = 24.sp)
                }

                Spacer(modifier = Modifier.width(16.dp))

                Button(
                    onClick = { viewModel.increment() },
                    modifier = Modifier.size(64.dp)
                ) {
                    Text("+", fontSize = 24.sp)
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            OutlinedButton(
                onClick = { viewModel.reset() }
            ) {
                Text("Reset Counter")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArchitectureScreenPreview() {
    MaterialTheme {
        ArchitectureScreen()
    }
}