package com.example.hesapmakinesi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HesapMakinesi()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HesapMakinesi() {

    var display by remember { mutableStateOf("0") }
    var ilkSayi by remember { mutableStateOf<Double?>(null) }
    var islem by remember { mutableStateOf<String?>(null) }
    var yeniSayiGiriliyor by remember { mutableStateOf(false) }

    fun sayiEkle(sayi: String) {
        if (yeniSayiGiriliyor) {
            display = sayi
            yeniSayiGiriliyor = false
        } else {
            if (display == "0") {
                display = sayi
            } else {
                display += sayi
            }
        }
    }

    fun islemSec(secim: String) {
        ilkSayi = display.toDoubleOrNull()
        islem = secim
        yeniSayiGiriliyor = true
    }

    fun hesapla() {
        val ikinciSayi = display.toDoubleOrNull() ?: return

        val sonuc = when (islem) {
            "+" -> ilkSayi?.plus(ikinciSayi)
            "-" -> ilkSayi?.minus(ikinciSayi)
            "×" -> ilkSayi?.times(ikinciSayi)
            "÷" -> ilkSayi?.div(ikinciSayi)
            else -> null
        }

        display = sonuc?.toString() ?: "0"
        ilkSayi = null
        islem = null
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Hesap Makinesi") })
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            Text(
                text = display,
                fontSize = 48.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                textAlign = TextAlign.End
            )

            // 7 8 9 ÷
            Satir("7", "8", "9", "÷", ::sayiEkle, ::islemSec)

            // 4 5 6 ×
            Satir("4", "5", "6", "×", ::sayiEkle, ::islemSec)

            // 1 2 3 -
            Satir("1", "2", "3", "-", ::sayiEkle, ::islemSec)

            // 0 C = +
            Row(modifier = Modifier.fillMaxWidth()) {

                Buton("0") { sayiEkle("0") }
                Buton("C") {
                    display = "0"
                    ilkSayi = null
                    islem = null
                }
                Buton("=") { hesapla() }
                Buton("+") { islemSec("+") }
            }
        }
    }
}

@Composable
fun Satir(
    a: String,
    b: String,
    c: String,
    islem: String,
    sayiEkle: (String) -> Unit,
    islemSec: (String) -> Unit
) {
    Row(modifier = Modifier.fillMaxWidth()) {

        Buton(a) { sayiEkle(a) }
        Buton(b) { sayiEkle(b) }
        Buton(c) { sayiEkle(c) }
        Buton(islem) { islemSec(islem) }
    }
}

@Composable
fun RowScope.Buton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .weight(1f)
            .padding(4.dp)
            .aspectRatio(1f),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text = text, fontSize = 22.sp)
    }
}