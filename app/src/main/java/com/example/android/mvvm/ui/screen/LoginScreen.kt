package com.example.android.mvvm.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen() {
    var phoneNumber by remember { mutableStateOf("") }
    var imageCode by remember { mutableStateOf("") }
    var smsCode by remember { mutableStateOf("") }
    var acceptedTerms by remember { mutableStateOf(false) }

    // Colors from CSS
    val PageBackground = Color(255, 255, 255, 255) // White based on section_1, page is light gray but content is white
    val TitleColor = Color(0, 0, 0, 217) // rgba(0, 0, 0, 0.85) => 255 * 0.85 = 216.75
    val PlaceholderColor = Color(0, 0, 0, 115) // rgba(0, 0, 0, 0.45) => 255 * 0.45 = 114.75
    val BorderColor = Color(0, 0, 0, 26) // rgba(0, 0, 0, 0.1) => 255 * 0.1 = 25.5
    val LinkColor = Color(0, 113, 236, 255) // rgba(0, 113, 236, 1)
    val ButtonDisabledColor = Color(215, 216, 217, 255) // rgba(215, 216, 217, 1)
    val ButtonTextColor = Color(255, 255, 255, 217) // rgba(255, 255, 255, 0.85)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {
        // Close Button (Positioned Absolute-like)
        IconButton(
            onClick = { /* TODO: Close action */ },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 22.dp, end = 2.dp) // margin: 22px 2px 0 314px (relative to flex box, but essentially top right)
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Close",
                tint = Color.Black, // Image was black-ish
                modifier = Modifier.size(24.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp) // Approximate side padding
        ) {
            Spacer(modifier = Modifier.height(86.dp)) // margin-top: 86px

            // Title
            Text(
                text = "手机号登录",
                style = TextStyle(
                    fontSize = 22.sp,
                    color = TitleColor,
                    fontWeight = FontWeight.Medium
                ),
                modifier = Modifier.align(alignment = Alignment.CenterHorizontally)// margin-left: 111px vs content width... approximation: Align left with inputs
            )

            Spacer(modifier = Modifier.height(60.dp)) // margin-top: 60px

            // 1. Phone Input
            // margin: 60px 18px 0 11px
            CustomInput(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                placeholder = "请输入手机号",
                keyboardType = KeyboardType.Phone,
                borderColor = BorderColor,
                placeholderColor = PlaceholderColor
            )

            Spacer(modifier = Modifier.height(20.dp)) // margin-top: 20px

            // 2. Image Verification Code Input
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                CustomInput(
                    value = imageCode,
                    onValueChange = { imageCode = it },
                    placeholder = "请输入图片验证码", // text_23
                    keyboardType = KeyboardType.Number,
                    modifier = Modifier.weight(1f),
                    borderColor = BorderColor,
                    placeholderColor = PlaceholderColor,
                    trailingContent = null
                )
                
                Spacer(modifier = Modifier.width(10.dp))
                
                // Mock Image Captcha
                Box(
                    modifier = Modifier
                        .height(30.dp) // height: 30px
                        .width(88.dp) // width: 88px
                        .background(Color(0xFFEEEEEE), RoundedCornerShape(4.dp))
                        .clickable { /* Refresh Captcha */ },
                    contentAlignment = Alignment.Center
                ) {
                     // CSS image_6 src
                    Text(
                        text = "3 x 8 =",
                        color = Color.DarkGray,
                        fontWeight = FontWeight.Bold,
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp)) // margin-top: 20px of text-wrapper_2

            // 3. SMS Verification Code Input
            CustomInput(
                value = smsCode,
                onValueChange = { smsCode = it },
                placeholder = "请输入验证码", // text_7
                keyboardType = KeyboardType.Number,
                borderColor = BorderColor,
                placeholderColor = PlaceholderColor,
                trailingContent = {
                    Text(
                        text = "获取验证码", // text_22
                        color = LinkColor,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .clickable { /* Get Code */ }
                            .padding(start = 8.dp)
                    )
                }
            )

            Spacer(modifier = Modifier.height(16.dp)) // margin-top: 16px (image-text_7)

            // Terms Checkbox
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(start = 0.dp) // margin-left: 11px
            ) {
                // Custom Checkbox size is small in design, using standard for now
                Checkbox(
                    checked = acceptedTerms,
                    onCheckedChange = { acceptedTerms = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = LinkColor,
                        uncheckedColor = Color.Gray,
                        checkmarkColor = Color.White
                    ),
                    modifier = Modifier.size(32.dp).padding(end = 4.dp)
                )
                Row {
                    Text(
                        text = "我已阅读并同意",
                        style = TextStyle(color = Color(0, 0, 0, 166), fontSize = 12.sp) // rgba(0,0,0,0.65)
                    )
                    Text(
                        text = "《隐私政策》",
                        style = TextStyle(color = LinkColor, fontSize = 12.sp),
                        modifier = Modifier.clickable { }
                    )
                    Text(
                        text = "、",
                        style = TextStyle(color = Color(0, 0, 0, 166), fontSize = 12.sp)
                    )
                    Text(
                        text = "《用户协议》",
                        style = TextStyle(color = LinkColor, fontSize = 12.sp),
                        modifier = Modifier.clickable { }
                    )
                }
            }

            Spacer(modifier = Modifier.height(44.dp)) // margin-top: 44px (text-wrapper_3)

            // Login Button
            val buttonColor = if (phoneNumber.isNotEmpty() && acceptedTerms) LinkColor else ButtonDisabledColor
            
            Button(
                onClick = { /* Login Action */ },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp), // Height not explicitly fixed in CSS padding, but wrapper is. 
                    // text-wrapper_3 padding 14px top/bottom + line-height 20px roughly = 48px
                shape = RoundedCornerShape(10.dp), // border-radius: 10px
                colors = ButtonDefaults.buttonColors(
                    containerColor = buttonColor,
                    contentColor = ButtonTextColor
                ),
                elevation = ButtonDefaults.buttonElevation(0.dp)
            ) {
                Text(
                    text = "登录",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun CustomInput(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Text,
    borderColor: Color = Color.Gray,
    placeholderColor: Color = Color.Gray,
    trailingContent: @Composable (() -> Unit)? = null
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true,
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(width = 0.5.dp, color = borderColor, shape = RoundedCornerShape(10.dp))
                    .padding(horizontal = 16.dp, vertical = 13.5.dp), // padding: 13.5px
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            color = placeholderColor,
                            fontSize = 16.sp
                        )
                    }
                    innerTextField()
                }
                if (trailingContent != null) {
                   trailingContent()
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}
