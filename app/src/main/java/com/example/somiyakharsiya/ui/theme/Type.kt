package com.example.somiyakharsiya.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.text.googlefonts.Font as GoogleFontRes
import androidx.compose.ui.unit.sp
import com.example.somiyakharsiya.R

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val NotoSerifKannada = FontFamily(
    GoogleFontRes(
        googleFont = GoogleFont("Noto Serif Kannada"),
        fontProvider = provider
    )
)

val NudiFont = FontFamily(
    Font(R.font.nudi_10_e)
)

val TimesNewRomanFont = FontFamily(
    Font(R.font.times_new_roman)
)

// Set of Material typography styles to start with
val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = NotoSerifKannada,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = NotoSerifKannada,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = NotoSerifKannada,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.5.sp
    ),
    titleMedium = TextStyle(
        fontFamily = NotoSerifKannada,
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        lineHeight = 24.sp
    ),
    labelMedium = TextStyle(
        fontFamily = TimesNewRomanFont,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp
    )
)
