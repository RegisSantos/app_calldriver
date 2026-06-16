package com.regis.calldriver.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.regis.calldriver.R
import com.regis.calldriver.ui.theme.MainBlack
import com.regis.calldriver.ui.theme.MainYellow

@Composable
fun HomeScreen(
    onLogoutClick: () -> Unit // Parâmetro para retornar à WelcomeScreen
) {
    // Estado para controlar a visibilidade do menu flutuante
    var menuExpandido by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MainBlack)
            .statusBarsPadding()
            .padding(16.dp)
    ) {

        // --- BLOCO DO TOPO (Baseado na imagem image_57abc1.png) ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            // Bloco da Esquerda: Ícone + Textos da Logo
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Ícone circular do CallDriver
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MainYellow),
                    contentAlignment = Alignment.Center
                ) {
                    // Substitua pelo ID correto do seu ícone/vetor se necessário
                    Icon(
                        painter = painterResource(id = android.R.drawable.ic_lock_silent_mode),
                        contentDescription = "Logo Icon",
                        tint = MainBlack,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Textos da Marca
                Column {
                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = SpanStyle(color = Color.White, fontWeight = FontWeight.ExtraBold)) { append("Call") }
                            withStyle(style = SpanStyle(color = MainYellow, fontWeight = FontWeight.ExtraBold)) { append("Driver") }
                        },
                        fontSize = 24.sp,
                        lineHeight = 28.sp
                    )
                    Text(
                        text = "Seu alerta. Do seu jeito.",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
            }

            // Bloco da Direita: Engrenagem de Configurações com Dropdown
            Box {
                IconButton(onClick = { menuExpandido = true }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Configurações",
                        tint = MainYellow,
                        modifier = Modifier.size(28.dp)
                    )
                }

                // --- DROPDOWN MENU CONFIGURADO ---
                DropdownMenu(
                    expanded = menuExpandido,
                    onDismissRequest = { menuExpandido = false },
                    offset = DpOffset(x = (-8).dp, y = 0.dp), // Alinha o menu elegantemente abaixo do botão
                    modifier = Modifier
                        .background(Color(0xFF1E1E1E), shape = RoundedCornerShape(12.dp)) // Fundo grafite escuro premium
                ) {
                    // Opção 1: Minha Conta
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "Minha conta",
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = Color.White
                            )
                        },
                        onClick = {
                            menuExpandido = false
                            // Lógica futura para abrir perfil
                        }
                    )

                    // Opção 2: Logout
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = "Logout",
                                color = Color.Red,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Logout,
                                contentDescription = null,
                                tint = Color.Red
                            )
                        },
                        onClick = {
                            menuExpandido = false
                            onLogoutClick() // Executa o redirecionamento imediato
                        }
                    )
                }
            }
        }

        // --- CONTEÚDO TEMPORÁRIO DO CENTRO DA TELA ---
        Box(
            modifier = Modifier
                .fillComponentToBottom()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Chegou até HomeScreen",
                color = MainYellow.copy(alpha = 0.4f),
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}

// Extensão utilitária apenas para organização do escopo do Box central
private fun Modifier.fillComponentToBottom() = this.fillMaxWidth().fillMaxHeight()