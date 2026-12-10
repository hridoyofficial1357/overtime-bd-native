
package com.overtimebd.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

private val Navy = Color(0xFF101827)
private val Teal = Color(0xFF12B8A6)
private val Background = Color(0xFFF3F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.rgb(16, 24, 39)
        window.navigationBarColor = android.graphics.Color.rgb(16, 24, 39)

        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Teal,
                    background = Background,
                    surface = Color.White
                )
            ) {
                OvertimeDashboard()
            }
        }
    }
}

@Composable
fun OvertimeDashboard() {
    var salary by rememberSaveable { mutableStateOf("12500") }
    var basic by rememberSaveable { mutableStateOf("6700") }
    var otRate by rememberSaveable { mutableStateOf("64.42") }
    var otHours by rememberSaveable { mutableStateOf("2") }
    var bonus by rememberSaveable { mutableStateOf("500") }
    var tiffin by rememberSaveable { mutableStateOf("0") }
    var night by rememberSaveable { mutableStateOf("0") }
    var absent by rememberSaveable { mutableStateOf("0") }

    val rate = otRate.toDoubleOrNull() ?: 0.0
    val hours = otHours.toDoubleOrNull() ?: 0.0
    val overtime = rate * hours
    val total = (salary.toDoubleOrNull() ?: 0.0) +
            overtime +
            (bonus.toDoubleOrNull() ?: 0.0) +
            (tiffin.toDoubleOrNull() ?: 0.0) +
            (night.toDoubleOrNull() ?: 0.0) -
            (absent.toDoubleOrNull() ?: 0.0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        Text(
            "OVERTIME BD",
            color = Navy,
            fontSize = 25.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            "Smart Salary Calculator",
            color = Color.Gray,
            fontSize = 13.sp
        )

        Spacer(Modifier.height(22.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = Navy),
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(22.dp)) {
                Text("মোট আনুমানিক বেতন",
                    color = Color.LightGray, fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                Text(
                    "৳ ${money(total)}",
                    color = Color.White,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                HorizontalDivider(color = Color.DarkGray)
                Spacer(Modifier.height(12.dp))
                Text(
                    "ওভারটাইম আয়: ৳ ${money(overtime)}",
                    color = Teal,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        Text(
            "বেতন ও হিসাব",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Navy
        )

        Spacer(Modifier.height(12.dp))

        InputField("মাসিক বেতন (৳)", salary) { salary = it }
        InputField("বেসিক বেতন (৳)", basic) { basic = it }
        InputField("প্রতি ঘণ্টা OT রেট (৳)", otRate) { otRate = it }
        InputField("মোট OT ঘণ্টা", otHours) { otHours = it }
        InputField("হাজিরা বোনাস (৳)", bonus) { bonus = it }
        InputField("টিফিন বিল (৳)", tiffin) { tiffin = it }
        InputField("নাইট বিল (৳)", night) { night = it }
        InputField("অনুপস্থিতির কর্তন (৳)", absent) { absent = it }

        Spacer(Modifier.height(18.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(18.dp)) {
                Text(
                    "হিসাবের বিবরণ",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Navy
                )
                Spacer(Modifier.height(14.dp))
                SummaryRow("মাসিক বেতন", salary.toDoubleOrNull() ?: 0.0)
                SummaryRow("ওভারটাইম", overtime)
                SummaryRow("হাজিরা বোনাস", bonus.toDoubleOrNull() ?: 0.0)
                SummaryRow("টিফিন বিল", tiffin.toDoubleOrNull() ?: 0.0)
                SummaryRow("নাইট বিল", night.toDoubleOrNull() ?: 0.0)
                SummaryRow("অনুপস্থিতির কর্তন",
                    -(absent.toDoubleOrNull() ?: 0.0))
                HorizontalDivider()
                Spacer(Modifier.height(10.dp))
                Text(
                    "সর্বমোট: ৳ ${money(total)}",
                    color = Teal,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        Spacer(Modifier.height(22.dp))

        OutlinedButton(
            onClick = {
                salary = "12500"
                basic = "6700"
                otRate = "64.42"
                otHours = "0"
                bonus = "500"
                tiffin = "0"
                night = "0"
                absent = "0"
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("রিসেট করুন")
        }

        Spacer(Modifier.height(20.dp))
        Text(
            "OVERTIME BD • Made for Bangladesh",
            color = Color.Gray,
            fontSize = 12.sp,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = { input ->
            if (input.isEmpty() ||
                input.matches(Regex("^\\d*\\.?\\d*$"))) {
                onValueChange(input)
            }
        },
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Decimal
        ),
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp)
    )
}

@Composable
fun SummaryRow(label: String, amount: Double) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = Color.DarkGray)
        Text(
            "৳ ${money(amount)}",
            color = Navy,
            fontWeight = FontWeight.SemiBold
        )
    }
}

fun money(value: Double): String {
    return String.format(Locale.US, "%.2f", value)
}
