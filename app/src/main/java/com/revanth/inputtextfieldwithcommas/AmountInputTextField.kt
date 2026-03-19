package com.revanth.inputtextfieldwithcommas

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType

@Composable
fun AmountInputField(
    modifier: Modifier = Modifier.fillMaxWidth(),
    value: String = "",
    onValueChange: (String) -> Unit,
    label: String = "Enter Amount"
) {

    val visualTransformation =
        DecimalInputVisualTransformation(DecimalFormatter())


    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(label)
        },
        visualTransformation = visualTransformation,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal
        ),
        singleLine = true,
        modifier = modifier
    )
}