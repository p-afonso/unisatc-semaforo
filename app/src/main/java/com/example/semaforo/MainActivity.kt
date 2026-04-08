package com.example.semaforo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SemaforoScreen()
            }
        }
    }
}

enum class CorSemaforo {
    VERMELHO, AMARELO, VERDE, AMARELO_PISCANTE, DESLIGADO
}

@Composable
fun SemaforoScreen() {
    var corAtual by remember { mutableStateOf(CorSemaforo.DESLIGADO) }
    var isAmareloPiscante by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(isAmareloPiscante) {
        if (isAmareloPiscante) {
            while (isAmareloPiscante) {
                corAtual = CorSemaforo.AMARELO
                delay(500)
                corAtual = CorSemaforo.DESLIGADO
                delay(500)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Semáforo",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Box(
            modifier = Modifier
                .width(120.dp)
                .height(300.dp)
                .background(Color.Black)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LuzSemaforo(
                    cor = if (corAtual == CorSemaforo.VERMELHO) Color.Red else Color.DarkGray,
                    ativa = corAtual == CorSemaforo.VERMELHO
                )
                LuzSemaforo(
                    cor = if (corAtual == CorSemaforo.AMARELO || corAtual == CorSemaforo.AMARELO_PISCANTE) Color.Yellow else Color.DarkGray,
                    ativa = corAtual == CorSemaforo.AMARELO || corAtual == CorSemaforo.AMARELO_PISCANTE
                )
                LuzSemaforo(
                    cor = if (corAtual == CorSemaforo.VERDE) Color.Green else Color.DarkGray,
                    ativa = corAtual == CorSemaforo.VERDE
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(
                onClick = {
                    isAmareloPiscante = false
                    corAtual = CorSemaforo.VERMELHO
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Vermelho")
            }

            Button(
                onClick = {
                    isAmareloPiscante = false
                    corAtual = CorSemaforo.AMARELO
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Amarelo")
            }

            Button(
                onClick = {
                    isAmareloPiscante = false
                    corAtual = CorSemaforo.VERDE
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Verde")
            }

            Button(
                onClick = {
                    corAtual = CorSemaforo.DESLIGADO
                    isAmareloPiscante = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Desligar")
            }

            Button(
                onClick = {
                    isAmareloPiscante = !isAmareloPiscante
                    if (!isAmareloPiscante) {
                        corAtual = CorSemaforo.DESLIGADO
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isAmareloPiscante) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
                )
            ) {
                Text(if (isAmareloPiscante) "Parar Piscar" else "Amarelo Piscante")
            }
        }
    }
}

@Composable
fun LuzSemaforo(cor: Color, ativa: Boolean) {
    Box(
        modifier = Modifier
            .size(60.dp)
            .clip(CircleShape)
            .background(if (ativa) cor else cor.copy(alpha = 0.3f))
    )
}