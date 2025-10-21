package com.example.tela_sobre

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tela_sobre.ui.theme.Tela_sobreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Tela_sobreTheme {
                SobreScreen()
            }
        }
    }
}

@Composable
fun SobreScreen() {
    Scaffold(
        bottomBar = { BottomNavigationBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))
            
            // Logo PAS
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo PAS",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(120.dp)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Título Sobre
            Text(
                text = "Sobre",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1976D2)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Conteúdo
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "O PAS - Painel de Acesso à Saúde é uma iniciativa desenvolvida em parceria com órgãos públicos de saúde, com o objetivo de ampliar a acessibilidade e promover maior eficiência no atendimento hospitalar.",
                    fontSize = 16.sp,
                    color = Color(0xFF1976D2),
                    textAlign = TextAlign.Justify,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "O sistema de saúde brasileiro enfrenta desafios significativos, especialmente relacionados ao tempo de espera em hospitais e prontos-socorros. Muitos cidadãos, em especial os que dependem exclusivamente do Sistema Único de Saúde (SUS), precisam lidar com filas extensas, deslocamentos desnecessários e, em alguns casos, acabam desistindo de buscar atendimento devido à demora.",
                    fontSize = 16.sp,
                    color = Color(0xFF1976D2),
                    textAlign = TextAlign.Justify,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Diante dessa realidade, o PAS foi criado como uma ferramenta prática, gratuita e de fácil acesso, permitindo à população encontrar hospitais próximos com base em sua localização e consultar o tempo estimado de espera para atendimento.",
                    fontSize = 16.sp,
                    color = Color(0xFF1976D2),
                    textAlign = TextAlign.Justify,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Nosso compromisso é contribuir para uma experiência mais transparente, ágil e eficiente no acesso aos serviços de saúde pública.",
                    fontSize = 16.sp,
                    color = Color(0xFF1976D2),
                    textAlign = TextAlign.Justify,
                    lineHeight = 24.sp,
                    fontWeight = FontWeight.Medium
                )
                
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = Color(0xFF2196F3),
        contentColor = Color.White
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Home, contentDescription = "Início", tint = Color.White) },
            label = { Text("Início", color = Color.White, fontSize = 12.sp) },
            selected = false,
            onClick = { /* Navegar para Início */ },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color(0xFF1976D2)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.LocationOn, contentDescription = "Mapa", tint = Color.White) },
            label = { Text("Mapa", color = Color.White, fontSize = 12.sp) },
            selected = false,
            onClick = { /* Navegar para Mapa */ },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color(0xFF1976D2)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Filled.Person, contentDescription = "Perfil", tint = Color.White) },
            label = { Text("Perfil", color = Color.White, fontSize = 12.sp) },
            selected = false,
            onClick = { /* Navegar para Perfil */ },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White,
                selectedTextColor = Color.White,
                unselectedTextColor = Color.White,
                indicatorColor = Color(0xFF1976D2)
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SobreScreenPreview() {
    Tela_sobreTheme {
        SobreScreen()
    }
}