package com.example.assignmentmilestokilometers

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.assignmentmilestokilometers.ui.theme.AssignmentMilesToKilometersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AssignmentMilesToKilometersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MilesToKilometers(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun MilesToKilometers(modifier: Modifier= Modifier){
    var miles by remember { mutableStateOf("") }
    var kilometers by remember { mutableStateOf("") }
    Column(
        modifier=modifier
            .padding(8.dp)
            .background(Color.White),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(
            text = "Miles to Kilometers",
            color = MaterialTheme.colorScheme.primary,
            modifier= Modifier.fillMaxWidth(),
        )
        TextField(
            value = miles,
            onValueChange = {
                miles= it
                kilometers = if (it.isNotEmpty()){
                    val mileValue=it.toDouble()
                    String.format("%.31f",mileValue * 1.609)
                }else "cannot convert"
            },
            label = {Text(text = "Miles")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier= Modifier.fillMaxWidth())
        Text(
            text = "Kilometers: $kilometers",
        )
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun MilesToKilometersPreview() {
    AssignmentMilesToKilometersTheme {
        MilesToKilometers()
    }
}