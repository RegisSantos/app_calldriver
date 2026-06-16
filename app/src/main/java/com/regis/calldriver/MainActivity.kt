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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.regis.calldriver.ui.screens.LoginScreen
import com.regis.calldriver.ui.screens.RegisterScreen
import com.regis.calldriver.ui.screens.WelcomeScreen
import com.regis.calldriver.ui.theme.CallDriverTheme
import com.regis.calldriver.ui.theme.MainBlack

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CallDriverTheme {
                // Estado de navegação controlado por texto: "welcome", "login" ou "register"
                var currentScreen by remember { mutableStateOf("welcome") }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MainBlack
                ) {
                    // O AnimatedContent gerencia a transição automaticamente baseado na mudança do 'currentScreen'
                    AnimatedContent(
                        targetState = currentScreen,
                        transitionSpec = {
                            // CONFIGURAÇÃO DOS TEMPOS (Ajuste aqui se quiser mais lento ou mais rápido)
                            val tempoFadeOut = 400      // Tempo que a tela antiga leva para sumir por completo
                            val tempoDeEspera = 200     // Tempo que a tela fica totalmente preta antes de surgir a nova
                            val tempoFadeIn = 500       // Tempo que a nova tela leva para aparecer por completo

                            fadeIn(
                                animationSpec = tween(
                                    durationMillis = tempoFadeIn,
                                    delayMillis = tempoFadeOut + tempoDeEspera // SÓ COMEÇA após o fadeOut + o intervalo
                                )
                            ) togetherWith fadeOut(
                                animationSpec = tween(
                                    durationMillis = tempoFadeOut
                                    // Começa imediatamente no momento do clique
                                )
                            )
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
                                onRegisterClick = { currentScreen = "register" }
                            )
                            "register" -> RegisterScreen(
                                onBackClick = { currentScreen = "welcome" },
                                onLoginClick = { currentScreen = "login" }
                            )
                        }
                    }
                }
            }
        }
    }
}