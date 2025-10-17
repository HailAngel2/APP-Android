package com.example.appangel_grupox.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import androidx.compose.ui.tooling.preview.Preview
import com.example.appangel_grupox.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    Scaffold(
        topBar = {
            // Barra superior con título
            TopAppBar(
                title = { Text("Mi App Kotlin") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        // Contenedor principal con espaciado interno y tamaño completo
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp), // espaciado uniforme entre hijos
            horizontalAlignment = Alignment.CenterHorizontally // elementos centrados horizontalmente
        ) {
            // Texto de bienvenida con color del tema
            Text(
                text = "¡Bienvenido!",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            // Botón con acción futura
            Button(
                onClick = { /* acción futura */ },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("Presióname", color = MaterialTheme.colorScheme.onPrimary)
            }

            // Imagen del logo, ajustada al ancho y con altura fija
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo App",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                contentScale = ContentScale.Fit
            )

            // Nuevo elemento visual: un texto explicativo
            Text(
                text = "Esta es una app de ejemplo usando Jetpack Compose.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 10.dp)
            )

            // Nuevo botón para mostrar otro ejemplo
            OutlinedButton(
                onClick = { /* otra acción */ },
                modifier = Modifier.fillMaxWidth(0.6f)
            ) {
                Text("Otro Botón")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    AppAngel_GrupoXTheme {
        HomeScreen()
    }
}
