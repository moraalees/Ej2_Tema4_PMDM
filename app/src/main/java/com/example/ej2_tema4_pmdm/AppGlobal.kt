package com.example.ej2_tema4_pmdm

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavegacion() {
    val nav = rememberNavController()

    NavHost(
        navController = nav,
        startDestination = "tiendas"
    ) {
        composable("tiendas") {
            PantallaPrincipal(
                tiendas = getTiendas(),
                irMapa = { nav.navigate("mapa") },
                irSensores = { nav.navigate("sensores") }
            )
        }
        composable("mapa") {
            PantallaMapa(
                tiendas = getTiendas(),
                onBack = { nav.popBackStack() }
            )
        }
        composable("sensores") {
            PantallaSensores(
                onBack = { nav.popBackStack() }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal(
    tiendas: List<Tienda>,
    irMapa: () -> Unit,
    irSensores: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tiendas de Cádiz") },
                actions = {
                    IconButton(onClick = irMapa) {
                        Icon(Icons.Default.Menu, contentDescription = "Mapa")
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                Button(
                    onClick = irSensores,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Face, contentDescription = "Sensores")
                    Spacer(Modifier.width(8.dp))
                    Text("Sensores")
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            VistaTiendas()
        }
    }
}