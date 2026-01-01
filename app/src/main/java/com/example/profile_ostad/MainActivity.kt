package com.example.profile_ostad

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    lateinit var profile: SharedPreferences
    private val nameState = mutableStateOf("")
    private val numberState = mutableStateOf("")
    private val gmailState = mutableStateOf("")
    private val dateState = mutableStateOf("")
    private val radioButtonState = mutableStateListOf(false, false)
    private val textErrorState = mutableStateListOf<Boolean>(false, false, false, false, false)


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        profile = getSharedPreferences("profile", MODE_PRIVATE)
        profile.edit().run {
            nameState.value = profile.getString(Keys.NAME, "") ?: ""
            numberState.value = profile.getString(Keys.NUMBER, "") ?: ""
            gmailState.value = profile.getString(Keys.EMAIL, "") ?: ""
            dateState.value = profile.getString(Keys.DATE, "") ?: ""
            radioButtonState[0] = profile.getBoolean(Keys.ONE, false)
            radioButtonState[1] = profile.getBoolean(Keys.TWO, false)
        }
        setContent {


            ShowUi()

        }
    }


    @Preview(
        device = Devices.PIXEL_5,
        showBackground = true,
        showSystemUi = true
    )
    @Composable
    fun ShowUi() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFFFFFF),
                            Color(0xFFFFEBDC),
                            Color(0xFFD4CCC7),
                        )
                    )
                ),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            HeaderApp()
            FormApp()
        }

    }


    @Composable
    fun HeaderApp() {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFE32A0D),
                            Color(0xFFFD937F),
                        )
                    ), shape = RoundedCornerShape(bottomEnd = 30.dp, bottomStart = 30.dp)
                ),

            ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                HeightSpacer(25)
                Text(
                    text = "پروفایل کاربری",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                HeightSpacer(10)
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Icon(
                        painterResource(R.drawable.edit),
                        "",
                        modifier = Modifier
                            .background(
                                color = Color(0x4BEEEEEE),
                                shape = CircleShape
                            )
                            .size(40.dp)
                            .padding(5.dp)
                    )
                    Image(
                        painter = painterResource(R.drawable.profile),
                        "",
                        modifier = Modifier.size(120.dp),

                        )
                    Icon(
                        painterResource(R.drawable.camera),
                        "",
                        modifier = Modifier
                            .background(
                                color = Color(0x4BEEEEEE),
                                shape = CircleShape
                            )
                            .size(40.dp)
                            .padding(5.dp)
                    )
                }

            }
        }
    }

    @Composable
    fun FormApp() {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            HeightSpacer(20)
            TextFieldCustom(
                "نام و نام خانوادگی :", value = nameState,
                placeholder = "نام",
                errorState = textErrorState[0]
            )
            HeightSpacer(20)
            TextFieldCustom(
                "شماره همراه :",
                value = numberState,
                textDirection = TextDirection.Ltr,
                keyboardType = KeyboardType.Number,
                placeholder = "09123456789",
                errorState = textErrorState[1]
            )
            HeightSpacer(20)
            TextFieldCustom(
                "ایمیل :",
                value = gmailState,
                textDirection = TextDirection.Ltr,
                keyboardType = KeyboardType.Email,
                placeholder = "yourEmail@gmail.com",
                errorState = textErrorState[2]
            )
            HeightSpacer(20)
            TextFieldCustom(
                "تاریخ تولد :",
                value = dateState,
                placeholder = "1404/9/23",
                errorState = textErrorState[3]
            )
            var errorColor : Color = Color.Black
            if (textErrorState[4])
                errorColor = Color.Red
            else
                errorColor = Color.Black
            HeightSpacer(20)
            Text(
                text = "جنسیت :",
                modifier = Modifier
                    .fillMaxWidth(),
                style = TextStyle(
                    textDirection = TextDirection.Rtl,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                ),
                color = errorColor
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            )
            {
                Text(
                    "مرد",
                    color = errorColor
                )
                RadioButton(
                    selected = radioButtonState[0],
                    onClick = {
                        radioButtonState[0] = true
                        radioButtonState[1] = false
                    }
                )
                Text(
                    "زن",
                    color = errorColor

                )
                RadioButton(
                    selected = radioButtonState[1],
                    onClick = {
                        radioButtonState[0] = false
                        radioButtonState[1] = true
                    }
                )

            }

            HeightSpacer(10)
            CustomButton()
        }


    }

    object Keys {
        const val NAME = "name"
        const val NUMBER = "number"
        const val EMAIL = "email"
        const val DATE = "date"
        const val ONE = "one"
        const val TWO = "two"
    }


    @Composable
    fun TextFieldCustom(
        text: String,
        value: MutableState<String>,
        textDirection: TextDirection = TextDirection.Rtl,
        keyboardType: KeyboardType = KeyboardType.Text,
        placeholder: String,
        errorState: Boolean
    ) {
        Text(
            text = text,
            modifier = Modifier
                .fillMaxWidth(),
            style = TextStyle(
                textDirection = TextDirection.Rtl,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        )
        HeightSpacer(2)


        TextField(
            value = value.value,
            onValueChange = {
                value.value = it
            },
            modifier = Modifier
                .fillMaxWidth(),
            shape = RoundedCornerShape(15.dp),
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Red,
                errorPlaceholderColor = Color.Red
            ),
            placeholder = {
                Text(
                    placeholder,
                    modifier = Modifier.fillMaxWidth(),
                    style = TextStyle(
                        textDirection = textDirection
                    )
                )
            },

            textStyle = TextStyle(
                textDirection = textDirection
            ),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            isError = errorState

        )
    }

    @Composable
    fun CustomButton() {
        Button(

            onClick = {
                if (nameState.value.length <= 3)
                    textErrorState[0] = true
                if (numberState.value.length <= 3)
                    textErrorState[1] = true
                if (gmailState.value.length <= 3)
                    textErrorState[2] = true
                if (dateState.value.length <= 3)
                    textErrorState[3] = true
                if (!radioButtonState[0] && !radioButtonState[1])
                    textErrorState[4] = true


                if (textErrorState.all { !it })
                    saveData()


            },
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFE593E),
                            Color(0xFFE02508),
                        )
                    ), shape = RoundedCornerShape(15.dp)
                ),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent
            )
        ) {
            Text(
                "ثبت تغییرات",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }

    @Composable
    fun HeightSpacer(height: Int) {
        Spacer(Modifier.height(height.dp))
    }

    @Composable
    fun WidthSpacer(width: Int) {
        Spacer(Modifier.width(width.dp))
    }

    fun saveData() {
        profile.edit().run {
            Toast.makeText(
                this@MainActivity,
                "ذخیره شد", Toast.LENGTH_SHORT
            ).show()
            textErrorState.replaceAll{false}
            putString(Keys.NAME, nameState.value)
            putString(Keys.NUMBER, numberState.value)
            putString(Keys.EMAIL, gmailState.value)
            putString(Keys.DATE, dateState.value)
            putBoolean(Keys.ONE, radioButtonState[0])
            putBoolean(Keys.TWO, radioButtonState[1])
            apply()
        }
    }
}

