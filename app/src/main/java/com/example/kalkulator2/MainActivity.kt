package com.example.kalkulator2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kalkulator2.ui.theme.Kalkulator2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            calc()
        }
    }
}

@Composable
fun calc() {
    Box(modifier = Modifier
                    .fillMaxSize(),
        contentAlignment = Alignment.Center
                    ){
        Column(horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(50.dp)){
            OutlinedTextField(
                value = "0",
                onValueChange = {}
            )
            OutlinedTextField(
                value = "0",
                onValueChange = {},
                modifier = Modifier.padding(vertical = 5.dp)
            )
            Row {
                // operations
                Column (modifier = Modifier.padding(horizontal = 10.dp)){
                    Button(onClick = {}) {
                        Text("+")
                    }
                    Button(onClick = {}) {
                        Text("-")
                    }
                    Button(onClick = {}) {
                        Text("*")
                    }
                    Button(onClick = {}) {
                        Text("/")
                    }
                }

                //numbers
                Column (modifier = Modifier.padding(horizontal = 10.dp)) {
                    Row {
                        Button(onClick = {}) {
                            Text("1")
                        }
                        Button(onClick = {}) {
                            Text("2")
                        }
                        Button(onClick = {}) {
                            Text("3")
                        }
                    }
                    Row {
                        Button(onClick = {}) {
                            Text("4")
                        }
                        Button(onClick = {}) {
                            Text("5")
                        }
                        Button(onClick = {}) {
                            Text("6")
                        }
                    }
                    Row {
                        Button(onClick = {}) {
                            Text("7")
                        }
                        Button(onClick = {}) {
                            Text("8")
                        }
                        Button(onClick = {}) {
                            Text("9")
                        }
                    }
                    Row {
                        Button(onClick = {}) {
                            Text("(")
                        }
                        Button(onClick = {}) {
                            Text("0")
                        }
                        Button(onClick = {}) {
                            Text(")")
                        }
                    }
                }


            }
            Row (horizontalArrangement = Arrangement.End,
                modifier = Modifier.fillMaxWidth()){
                //backspace
                Button(onClick = {}) {
                    Text("delete")
                }
            }
        }
}
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Kalkulator2Theme {
        calc()
    }
}