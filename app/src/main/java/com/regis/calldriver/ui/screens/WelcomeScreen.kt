package com.regis.calldriver.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import com.regis.calldriver.ui.theme.MainBlack
import com.regis.calldriver.ui.theme.MainYellow
import com.regis.calldriver.ui.theme.White

@Composable
fun WelcomeScreen(
    onNavigateToLogin: () -> Unit,
    onNavigateToRegister: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBlack)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center // Alinha todo o bloco no centro vertical da tela
    ) {

        // 1. Bloco do Título e Subtítulo com duas cores na mesma palavra
        Text(
            text = androidx.compose.ui.text.buildAnnotatedString {
                // Primeira parte: "Call" em Branco
                append("Call")
                addStyle(
                    style = androidx.compose.ui.text.SpanStyle(
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    start = 0,
                    end = 4
                )
                // Segunda parte: "Driver" em Amarelo
                append("Driver")
                addStyle(
                    style = androidx.compose.ui.text.SpanStyle(
                        color = MainYellow,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    start = 4,
                    end = 10
                )
            },
            fontSize = 46.sp
        )

        Text(
            text = "Seu alerta. Do seu jeito.",
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.padding(top = 4.dp)
        )

        // 2. Espaço controlado entre o texto e o primeiro botão (40dp de distância)
        Spacer(modifier = Modifier.height(40.dp))

        // 3. Bloco de Botões de Ação
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Botão ENTRAR
            Button(
                onClick = onNavigateToLogin,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MainYellow,
                    contentColor = MainBlack
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "ENTRAR",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Botão CADASTRAR
            OutlinedButton(
                onClick = onNavigateToRegister,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                border = BorderStroke(2.dp, White),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MainYellow
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "CADASTRAR",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}