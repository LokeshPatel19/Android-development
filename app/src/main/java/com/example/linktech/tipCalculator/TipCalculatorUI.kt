@file:Suppress("DEPRECATION")

package com.example.linktech.tipCalculator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.ceil

@Composable
fun TipCalculatorScreen() {
    // 1. STATE VARIABLES (Remember user inputs across screen updates)
    var billInput by remember { mutableStateOf("") }
    var tipPercentInput by remember { mutableStateOf("15") }
    var roundUp by remember { mutableStateOf(false) }

    // 2. VALIDATION & SAFE CONVERSION
    // toDoubleOrNull() safely returns null if user types letters or leaves it empty
    val billAmount = billInput.toDoubleOrNull()
    val tipPercent = tipPercentInput.toDoubleOrNull()

    // Check if inputs are invalid (not empty, and either non-numeric or negative)
    val isBillInvalid = billInput.isNotEmpty() && (billAmount == null || billAmount < 0)
    val isTipInvalid = tipPercentInput.isNotEmpty() && (tipPercent == null || tipPercent < 0)

    // 3. CALCULATION LOGIC
    val safeBill = if (billAmount != null && billAmount >= 0) billAmount else 0.0
    val safeTip = if (tipPercent != null && tipPercent >= 0) tipPercent else 0.0

    var tipAmount = safeBill * (safeTip / 100.0)
    if (roundUp) {
        tipAmount = ceil(tipAmount) // Rounds up to the nearest whole number
    }
    val totalBill = safeBill + tipAmount

    // Format numbers cleanly as Indian Rupees (₹)
    val currencyFormatter = NumberFormat.getCurrencyInstance(Locale("en", "IN"))

    // 4. UI LAYOUT
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Tip Calculator",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Bill Amount Input
        OutlinedTextField(
            value = billInput,
            onValueChange = { billInput = it },
            label = { Text("Bill Amount (₹)") },
            singleLine = true,
            isError = isBillInvalid,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        if (isBillInvalid) {
            Text(
                text = "Please enter a valid positive number",
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tip Percentage Input
        OutlinedTextField(
            value = tipPercentInput,
            onValueChange = { tipPercentInput = it },
            label = { Text("Tip Percentage (%)") },
            singleLine = true,
            isError = isTipInvalid,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )
        if (isTipInvalid) {
            Text(
                text = "Please enter a valid positive percentage",
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Round Up Switch Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Round up tip?", fontSize = 16.sp)
            Switch(
                checked = roundUp,
                onCheckedChange = { roundUp = it }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Output Display Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Tip Amount: ${currencyFormatter.format(tipAmount)}",
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Total Bill: ${currencyFormatter.format(totalBill)}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}