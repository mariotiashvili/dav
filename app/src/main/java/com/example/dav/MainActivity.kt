package com.example.dav

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dav.ui.theme.*
import java.util.Calendar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StudentFormTheme {
                StudentFormScreen()
            }
        }
    }
}

@Composable
fun StudentFormScreen() {
    val context = LocalContext.current

    var nameState      by remember { mutableStateOf("") }
    var surnameState   by remember { mutableStateOf("") }
    var emailState     by remember { mutableStateOf("") }
    var dateState      by remember { mutableStateOf("") }
    var selectedOption by remember { mutableStateOf("") }
    var isAgreed       by remember { mutableStateOf(false) }

    val directions = listOf("Android", "iOS", "Web")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepInk)
    ) {
        Box(
            modifier = Modifier
                .size(220.dp)
                .offset(x = 160.dp, y = (-60).dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(NeonLime.copy(alpha = 0.18f), Color.Transparent)
                    ),
                    shape = RoundedCornerShape(50)
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 48.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(0.dp)

        ) {

            Text(
                text = "STUDENT\nFORM",
                color = NeonLime,
                fontSize = 48.sp,
                fontWeight = FontWeight.Black,
                lineHeight = 52.sp,
                letterSpacing = (-1).sp
            )
            Text(
                text = "შეავსეთ ყველა ველი",
                color = SubtleGray,
                fontSize = 13.sp,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(top = 6.dp, bottom = 36.dp)
            )

            FormLabel("სახელი")
            Spacer(Modifier.height(6.dp))
            StyledTextField(value = nameState, onValueChange = { nameState = it }, placeholder = "მაგ: გიორგი")

            Spacer(Modifier.height(20.dp))

            FormLabel("გვარი")
            Spacer(Modifier.height(6.dp))
            StyledTextField(value = surnameState, onValueChange = { surnameState = it }, placeholder = "მაგ: მამულაშვილი")

            Spacer(Modifier.height(20.dp))

            FormLabel("იმეილი")
            Spacer(Modifier.height(6.dp))
            StyledTextField(value = emailState, onValueChange = { emailState = it }, placeholder = "you@example.com")

            Spacer(Modifier.height(20.dp))

            FormLabel("თარიღი")
            Spacer(Modifier.height(6.dp))
            DatePickerField(dateState = dateState, onDateSelected = { dateState = it })

            Spacer(Modifier.height(32.dp))
            HorizontalDivider(color = FieldBorder, thickness = 1.dp)
            Spacer(Modifier.height(28.dp))

            FormLabel("თქვენი ფავორიტი მიმართულება")
            Spacer(Modifier.height(14.dp))

            directions.forEach { option ->
                StyledRadioOption(
                    label = option,
                    selected = selectedOption == option,
                    onClick = { selectedOption = option }
                )
                Spacer(Modifier.height(10.dp))
            }

            Spacer(Modifier.height(28.dp))
            HorizontalDivider(color = FieldBorder, thickness = 1.dp)
            Spacer(Modifier.height(28.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(14.dp))
                    .background(FieldBg)
                    .border(1.dp, if (isAgreed) NeonLime.copy(alpha = 0.4f) else FieldBorder, RoundedCornerShape(14.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "ვეთანხმები წესებს და პირობებს",
                    color = if (isAgreed) SoftCream else SubtleGray,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = isAgreed,
                    onCheckedChange = { isAgreed = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor   = DeepInk,
                        checkedTrackColor   = NeonLime,
                        uncheckedThumbColor = SubtleGray,
                        uncheckedTrackColor = FieldBorder,
                        uncheckedBorderColor = FieldBorder
                    )
                )
            }

            Spacer(Modifier.height(40.dp))

            Button(
                onClick = {
                    val allFilled = nameState.isNotBlank()
                            && surnameState.isNotBlank()
                            && emailState.isNotBlank()
                            && dateState.isNotBlank()

                    if (!allFilled || selectedOption.isBlank() || !isAgreed) {
                        Toast.makeText(context, "შეავსეთ ყველა ველი!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "მონაცემები გაიგზავნა!", Toast.LENGTH_SHORT).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NeonLime,
                    contentColor   = DeepInk
                )
            ) {
                Text(
                    text = "SUBMIT",
                    fontWeight = FontWeight.Black,
                    fontSize = 16.sp,
                    letterSpacing = 3.sp
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
fun FormLabel(text: String) {
    Text(
        text = text.uppercase(),
        color = SubtleGray,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 2.sp
    )
}

@Composable
fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text(placeholder, color = SubtleGray, fontSize = 14.sp) },
        modifier = Modifier
            .fillMaxWidth()
            .background(FieldBg, RoundedCornerShape(12.dp)),
        shape = RoundedCornerShape(12.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor        = SoftCream,
            unfocusedTextColor      = SoftCream,
            focusedBorderColor      = NeonLime.copy(alpha = 0.7f),
            unfocusedBorderColor    = FieldBorder,
            cursorColor             = NeonLime,
            focusedContainerColor   = FieldBg,
            unfocusedContainerColor = FieldBg
        )
    )
}

@Composable
fun DatePickerField(
    dateState: String,
    onDateSelected: (String) -> Unit
) {
    val context  = LocalContext.current
    val calendar = Calendar.getInstance()

    val displayText = if (dateState.isBlank()) "აირჩიეთ თარიღი" else dateState
    val textColor   = if (dateState.isBlank()) SubtleGray else SoftCream

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(FieldBg)
            .border(1.dp, FieldBorder, RoundedCornerShape(12.dp))
            .clickable {
                DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        onDateSelected("%02d/%02d/%04d".format(day, month + 1, year))
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).show()
            }
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = displayText, color = textColor, fontSize = 14.sp)
            Text(text = "📅", fontSize = 18.sp)
        }
    }
}

@Composable
fun StyledRadioOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) NeonLime.copy(alpha = 0.08f) else FieldBg)
            .border(
                width = 1.5.dp,
                color = if (selected) NeonLime.copy(alpha = 0.6f) else FieldBorder,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor   = NeonLime,
                unselectedColor = SubtleGray
            )
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = label,
            color = if (selected) SoftCream else SubtleGray,
            fontSize = 15.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}