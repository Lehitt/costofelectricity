package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Label
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.costofelectricity.ui.theme.CostOfElectricityTheme
import kotlin.ranges.rangeTo

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CostOfElectricityTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CostOfElectricity (
                        modifier = Modifier.padding(innerPadding)
                    )


                // Greeting(
                    //    name = "Android",
                      //  modifier = Modifier.padding(innerPadding)
                    //)
                }
            }
        }
    }
}

@Composable
fun CostOfElectricity (
    modifier: Modifier = Modifier
){
    var consumption by remember {
        mutableStateOf("0")
    }

    var price by remember {
        mutableFloatStateOf(0.25f)
    }

    var reducedVat by remember {
        mutableStateOf(false)
    }

    val consumptionValue = consumption.toFloatOrNull() ?:0f

    val vat = if(reducedVat) 10f else 24f

    val cost = price * consumptionValue

    val vatCost = cost*vat/100

    val total = cost + vatCost





    Column(
        modifier = modifier.padding(all = 16.dp),
        verticalArrangement= Arrangement.spacedBy(space = 12.dp)
    ) {
        Text(
            text = "Cost of electricity",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        OutlinedTextField(
            value = consumption,
            onValueChange = {newConsumption  ->
            consumption = newConsumption},
            label = {Text(text = "consumption kWh")}
        )
        Text(text = "price/kwh: %.2f e".format(price))
        Slider(
            value = price,
            onValueChange = {newPrice->
                price = newPrice
            },
            valueRange = 0.25f..1.50f
        )
        Row (
            verticalAlignment = Alignment.CenterVertically
            ){
            Checkbox(
                checked = reducedVat,
                onCheckedChange = {
                    newReducedVat ->
                    reducedVat = newReducedVat
                }
            )
            Text(text = "VAT 10%")
        }

        Surface(modifier = Modifier
            .align(Alignment.CenterHorizontally)
            .padding(top = 20.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
        ){
            Text(
                text = "%.2f e".format(total)
            )
        }
    }}




//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
  //  Text(
    //    text = "Hello $name!",
      //  modifier = modifier
    //)
//}

//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
    //CostOfElectricityTheme {
//        Greeting("Android")
    //}
    //}