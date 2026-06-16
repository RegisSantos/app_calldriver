package com.regis.calldriver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.regis.calldriver.ui.screens.HomeScreen // IMPORTADO: Nova Tela Principal
import com.regis.calldriver.ui.screens.LoginScreen
import com.regis.calldriver.ui.screens.RegisterScreen
import com.regis.calldriver.ui.screens.WelcomeScreen
import com.regis.calldriver.ui.theme.CallDriverTheme
import com.regis.calldriver.ui.theme.MainBlack
import com.regis.calldriver.ui.theme.MainYellow
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CallDriverTheme {
                var currentScreen by remember { mutableStateOf("welcome") }

                val snackbarHostState = remember { SnackbarHostState() }
                val coroutineScope = rememberCoroutineScope()

                var isSucesso by remember { mutableStateOf(false) }

                // ATUALIZADO: O método agora aceita uma ação de callback para rodar APÓS o alerta sumir
                val mostrarAlerta = { mensagem: String, onComplete: () -> Unit ->
                    coroutineScope.launch {
                        isSucesso = mensagem.contains("sucesso", ignoreCase = true)

                        snackbarHostState.currentSnackbarData?.dismiss()

                        // Criamos uma nova Job paralela apenas para fechar o alerta após 3 segundos (3000ms)
                        val dismissJob = launch {
                            kotlinx.coroutines.delay(3000)
                            snackbarHostState.currentSnackbarData?.dismiss()
                        }

                        // Esta linha suspende a execução até que o Snackbar seja dispensado (pelo tempo normal ou pelo dismiss manual acima)
                        snackbarHostState.showSnackbar(mensagem)

                        // Cancela o timer caso o snackbar tenha sumido por outro motivo antes do tempo
                        dismissJob.cancel()

                        // Executa a navegação apenas após o fim do alerta
                        onComplete()
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MainBlack
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {

                        AnimatedContent(
                            targetState = currentScreen,
                            transitionSpec = {
                                val tempoFadeOut = 400
                                val tempoDeEspera = 200
                                val tempoFadeIn = 500
                                fadeIn(animationSpec = tween(tempoFadeIn, tempoFadeOut + tempoDeEspera)) togetherWith
                                        fadeOut(animationSpec = tween(tempoFadeOut))
                            },
                            label = "NavegacaoCinematografica"
                        ) { targetScreen ->
                            when (targetScreen) {
                                "welcome" -> WelcomeScreen(
                                    onNavigateToLogin = { currentScreen = "login" },
                                    onNavigateToRegister = { currentScreen = "register" }
                                )
                                "login" -> LoginScreen(
                                    onBackClick = { currentScreen = "welcome" },
                                    onRegisterClick = { currentScreen = "register" },
                                    onShowAlert = { msg, onComplete ->
                                        mostrarAlerta(msg) {
                                            // Se o login for bem sucedido, redireciona para home
                                            if (msg.contains("sucesso", ignoreCase = true)) {
                                                currentScreen = "home"
                                            }
                                            onComplete()
                                        }
                                    }
                                )
                                "register" -> RegisterScreen(
                                    onBackClick = { currentScreen = "welcome" },
                                    onLoginClick = { currentScreen = "login" },
                                    onShowAlert = { msg, onComplete ->
                                        mostrarAlerta(msg) {
                                            // Se o cadastro for bem sucedido, redireciona para login
                                            if (msg.contains("sucesso", ignoreCase = true)) {
                                                currentScreen = "login"
                                            }
                                            onComplete()
                                        }
                                    }
                                )
                                "home" -> HomeScreen(onLogoutClick = { currentScreen = "welcome" }) // ADICIONADO: Rota para a tela principal
                            }
                        }

                        SnackbarHost(
                            hostState = snackbarHostState,
                            modifier = Modifier
                                .align(Alignment.TopCenter)
                                .statusBarsPadding()
                                .padding(top = 16.dp, start = 16.dp, end = 16.dp)
                        ) { data ->
                            val fundoAlerta = if (isSucesso) Color(0xFF2E7D32) else Color.White
                            val textoAlerta = if (isSucesso) Color.White else MainBlack

                            Snackbar(
                                containerColor = fundoAlerta,
                                contentColor = textoAlerta,
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(
                                    text = data.visuals.message,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}