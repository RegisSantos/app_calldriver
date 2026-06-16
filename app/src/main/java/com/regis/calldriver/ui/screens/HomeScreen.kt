package com.regis.calldriver.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale // <--- Import correto da função nativa do Compose
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.regis.calldriver.R
import com.regis.calldriver.ui.theme.MainBlack
import com.regis.calldriver.ui.theme.MainYellow
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    onLogoutClick: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val principalScrollState = rememberScrollState()
    val appsScrollState = rememberScrollState()

    var menuExpandido by remember { mutableStateOf(false) }
    var monitoramentoAtivo by remember { mutableStateOf(true) }

    var uberMarcado by remember { mutableStateOf(true) }
    var noventaNoveMarcado by remember { mutableStateOf(true) }
    var ifoodMarcado by remember { mutableStateOf(true) }
    var indriveMarcado by remember { mutableStateOf(true) }

    var abaSelecionada by remember { mutableIntStateOf(0) }

    LaunchedEffect(monitoramentoAtivo) {
        if (!monitoramentoAtivo) {
            uberMarcado = false
            noventaNoveMarcado = false
            ifoodMarcado = false
            indriveMarcado = false
        }
    }

    fun gerenciarCliqueApp(nomeApp: String, statusAtual: Boolean, onToggle: (Boolean) -> Unit) {
        val novoStatus = !statusAtual
        onToggle(novoStatus)
        coroutineScope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            val mensagem = if (novoStatus) "$nomeApp está sendo monitorado" else "$nomeApp não está sendo monitorado"
            snackbarHostState.showSnackbar(mensagem)
        }
    }

    fun mostrarAlertaDesenvolvimento() {
        coroutineScope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar("funcionalidade em desenvolvimento")
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF0F0F0F),
                tonalElevation = 8.dp,
                modifier = Modifier
                    .navigationBarsPadding()
                    .height(76.dp)
            ) {
                NavigationBarItem(
                    selected = abaSelecionada == 0,
                    onClick = { abaSelecionada = 0 },
                    icon = { Icon(imageVector = Icons.Default.Home, contentDescription = "Início", modifier = Modifier.size(24.dp)) },
                    label = { Text("Início", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MainYellow,
                        selectedTextColor = MainYellow,
                        unselectedIconColor = Color.White.copy(alpha = 0.4f),
                        unselectedTextColor = Color.White.copy(alpha = 0.4f),
                        indicatorColor = Color.Transparent
                    )
                )
                NavigationBarItem(
                    selected = abaSelecionada == 1,
                    onClick = { mostrarAlertaDesenvolvimento() },
                    icon = { Icon(imageVector = Icons.Default.MusicNote, contentDescription = "Sons", modifier = Modifier.size(24.dp)) },
                    label = { Text("Sons", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MainYellow,
                        selectedTextColor = MainYellow,
                        unselectedIconColor = Color.White.copy(alpha = 0.4f),
                        unselectedTextColor = Color.White.copy(alpha = 0.4f),
                        indicatorColor = Color.Transparent
                    )
                )
                NavigationBarItem(
                    selected = abaSelecionada == 2,
                    onClick = { mostrarAlertaDesenvolvimento() },
                    icon = { Icon(imageVector = Icons.Default.Star, contentDescription = "Premium", modifier = Modifier.size(24.dp)) },
                    label = { Text("Premium", fontSize = 11.sp, fontWeight = FontWeight.Medium) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MainYellow,
                        selectedTextColor = MainYellow,
                        unselectedIconColor = Color.White.copy(alpha = 0.4f),
                        unselectedTextColor = Color.White.copy(alpha = 0.4f),
                        indicatorColor = Color.Transparent
                    )
                )
            }
        },
        containerColor = MainBlack
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(principalScrollState)
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {

                // --- TOPO ---
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_calldriver_logo),
                            contentDescription = "Logo CallDriver",
                            contentScale = ContentScale.Fit,
                            modifier = Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = buildAnnotatedString {
                                    withStyle(style = SpanStyle(color = Color.White, fontWeight = FontWeight.ExtraBold)) { append("Call") }
                                    withStyle(style = SpanStyle(color = MainYellow, fontWeight = FontWeight.ExtraBold)) { append("Driver") }
                                },
                                fontSize = 22.sp,
                                lineHeight = 26.sp
                            )
                            Text(
                                text = "Seu alerta. Do seu jeito.",
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.6f)
                            )
                        }
                    }

                    Box {
                        IconButton(onClick = { menuExpandido = true }) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "Configurações",
                                tint = MainYellow,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        MaterialTheme(
                            colorScheme = MaterialTheme.colorScheme.copy(
                                surface = Color(0xFF1E1E1E),
                                surfaceContainer = Color(0xFF1E1E1E)
                            )
                        ) {
                            DropdownMenu(
                                expanded = menuExpandido,
                                onDismissRequest = { menuExpandido = false },
                                offset = DpOffset(x = (-8).dp, y = 4.dp),
                                modifier = Modifier
                                    .width(160.dp)
                                    .background(Color(0xFF1E1E1E), shape = RoundedCornerShape(12.dp))
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { menuExpandido = false }
                                        .padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(text = "Minha conta", color = Color.White, fontSize = 14.sp)
                                }
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            menuExpandido = false
                                            onLogoutClick()
                                        }
                                        .padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(imageVector = Icons.AutoMirrored.Filled.Logout, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp))
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(text = "Logout", color = Color.Red, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // --- PAINEL PRINCIPAL (STATUS) ---
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, MainYellow.copy(alpha = 0.5f)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F0F0F))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .background(MainYellow),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Status Som",
                                    tint = MainBlack,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(text = "CallDriver", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                Text(
                                    text = if (monitoramentoAtivo) "ATIVADO" else "DESATIVADO",
                                    color = if (monitoramentoAtivo) MainYellow else Color.White.copy(alpha = 0.4f),
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Spacer(modifier = Modifier.height(1.dp))
                                Text(
                                    text = if (monitoramentoAtivo) "O app está monitorando as notificações." else "Nenhuma notificação monitorada.",
                                    color = Color.White.copy(alpha = 0.6f),
                                    fontSize = 11.sp,
                                    lineHeight = 14.sp
                                )
                            }
                        }
                        Switch(
                            checked = monitoramentoAtivo,
                            onCheckedChange = { monitoramentoAtivo = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = MainYellow,
                                uncheckedThumbColor = Color(0xFF7A7A7A),
                                uncheckedTrackColor = Color(0xFF222222),
                                checkedBorderColor = Color.Transparent,
                                uncheckedBorderColor = Color(0xFF444444)
                            ),
                            modifier = Modifier.scale(0.9f) // Usa o import nativo perfeitamente
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // --- SEÇÃO: APLICATIVOS MONITORADOS ---
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Aplicativos monitorados",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable(enabled = monitoramentoAtivo) { mostrarAlertaDesenvolvimento() }
                    ) {
                        Text(
                            text = "Editar",
                            color = if (monitoramentoAtivo) MainYellow else Color.White.copy(alpha = 0.3f),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = null,
                            tint = if (monitoramentoAtivo) MainYellow else Color.White.copy(alpha = 0.3f),
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(if (monitoramentoAtivo) 1f else 0.4f),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F0F0F))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(appsScrollState)
                            .padding(horizontal = 12.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ItemAppMonitorado(
                            nome = "Uber",
                            imageUrl = "https://i.ibb.co/zHtSFLzf/uber.png",
                            estaMarcado = uberMarcado,
                            podeInteragir = monitoramentoAtivo,
                            onSquareClick = { gerenciarCliqueApp("Uber", uberMarcado) { uberMarcado = it } }
                        )

                        ItemAppMonitorado(
                            nome = "99",
                            imageUrl = "https://i.ibb.co/rTRRvYD/99.png",
                            estaMarcado = noventaNoveMarcado,
                            podeInteragir = monitoramentoAtivo,
                            onSquareClick = { gerenciarCliqueApp("99", noventaNoveMarcado) { noventaNoveMarcado = it } }
                        )

                        ItemAppMonitorado(
                            nome = "inDrive",
                            imageUrl = "https://i.ibb.co/yFYhqTVf/indriver.png",
                            estaMarcado = indriveMarcado,
                            podeInteragir = monitoramentoAtivo,
                            onSquareClick = { gerenciarCliqueApp("inDrive", indriveMarcado) { indriveMarcado = it } }
                        )

                        ItemAppMonitorado(
                            nome = "iFood",
                            imageUrl = "https://i.ibb.co/TDkDLV53/iphood.png",
                            estaMarcado = ifoodMarcado,
                            podeInteragir = monitoramentoAtivo,
                            onSquareClick = { gerenciarCliqueApp("iFood", ifoodMarcado) { ifoodMarcado = it } }
                        )

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable(enabled = monitoramentoAtivo) { mostrarAlertaDesenvolvimento() }
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(60.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(Color(0xFF1A1A1A)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Adicionar",
                                    tint = Color.White.copy(alpha = 0.4f),
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = "Adicionar", color = Color.White.copy(alpha = 0.4f), fontSize = 11.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // --- BLOCO: SONS E VIBRAÇÃO ---
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .alpha(if (monitoramentoAtivo) 1f else 0.4f),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F0F0F))
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        ItemSomVibracao(
                            titulo = "Som do alerta",
                            subtitulo = "Som atual: Chamada Clássica",
                            icone = Icons.Default.MusicNote,
                            subtituloColor = Color.White.copy(alpha = 0.5f),
                            podeInteragir = monitoramentoAtivo,
                            onClick = { mostrarAlertaDesenvolvimento() }
                        )

                        HorizontalDivider(color = Color(0xFF1A1A1A), thickness = 1.dp, modifier = Modifier.padding(horizontal = 14.dp))

                        ItemSomVibracao(
                            titulo = "Volume do alerta",
                            subtitulo = "80%",
                            icone = Icons.AutoMirrored.Filled.VolumeUp,
                            subtituloColor = MainYellow,
                            podeInteragir = monitoramentoAtivo,
                            onClick = { mostrarAlertaDesenvolvimento() }
                        )

                        HorizontalDivider(color = Color(0xFF1A1A1A), thickness = 1.dp, modifier = Modifier.padding(horizontal = 14.dp))

                        ItemSomVibracao(
                            titulo = "Vibração",
                            subtitulo = "Padrão",
                            icone = Icons.Default.Vibration,
                            subtituloColor = MainYellow,
                            podeInteragir = monitoramentoAtivo,
                            onClick = { mostrarAlertaDesenvolvimento() }
                        )

                        HorizontalDivider(color = Color(0xFF1A1A1A), thickness = 1.dp, modifier = Modifier.padding(horizontal = 14.dp))

                        ItemSomVibracao(
                            titulo = "Silenciar som original",
                            subtitulo = "Ativado",
                            icone = Icons.Default.NotificationsOff,
                            subtituloColor = MainYellow,
                            podeInteragir = monitoramentoAtivo,
                            onClick = { mostrarAlertaDesenvolvimento() }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // --- BLOCO: SEJA PREMIUM ---
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    border = BorderStroke(1.dp, MainYellow.copy(alpha = 0.3f)),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F0F0F))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF1A1A1A)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Coroa Premium",
                                    tint = MainYellow,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Seja Premium",
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(1.dp))
                                Text(
                                    text = "Acesse sons exclusivos, personalize seus alertas e muito mais!",
                                    color = Color.White.copy(alpha = 0.6f),
                                    fontSize = 11.sp,
                                    lineHeight = 15.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        Button(
                            onClick = { mostrarAlertaDesenvolvimento() },
                            colors = ButtonDefaults.buttonColors(containerColor = MainYellow),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.height(34.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Ver planos",
                                    color = MainBlack,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(2.dp))
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = MainBlack,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // --- NOTIFICAÇÃO ALERTA (SNACKBAR) ---
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .statusBarsPadding()
                    .padding(16.dp)
            ) { snackbarData ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp)
                ) {
                    Text(
                        text = snackbarData.visuals.message,
                        color = Color.Black,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                }
            }
        }
    }
}

// --- FUNÇÕES COMPOSABLE AUXILIARES ---

@Composable
fun ItemAppMonitorado(
    nome: String,
    imageUrl: String,
    estaMarcado: Boolean,
    podeInteragir: Boolean,
    onSquareClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable(enabled = podeInteragir) { onSquareClick() }
    ) {
        Box(modifier = Modifier.size(72.dp)) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Ícone do $nome",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(64.dp)
                    .align(Alignment.BottomStart)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF1A1A1A))
            )

            Box(
                modifier = Modifier
                    .size(20.dp)
                    .align(Alignment.TopEnd)
                    .clip(CircleShape)
                    .background(if (estaMarcado) MainYellow else Color.Black)
                    .border(1.5.dp, MainYellow, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                if (estaMarcado) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Marcado",
                        tint = MainBlack,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = nome,
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal
        )
    }
}

@Composable
fun ItemSomVibracao(
    titulo: String,
    subtitulo: String,
    icone: ImageVector,
    subtituloColor: Color,
    podeInteragir: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = podeInteragir) { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1A1A1A)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icone,
                    contentDescription = null,
                    tint = MainYellow,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = titulo,
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitulo,
                    color = subtituloColor,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Normal
                )
            }
        }

        Icon(
            imageVector = Icons.Default.ChevronRight,
            contentDescription = "Acessar",
            tint = Color.White.copy(alpha = 0.3f),
            modifier = Modifier.size(20.dp)
        )
    }
}