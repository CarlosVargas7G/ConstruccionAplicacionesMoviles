package com.example.tarjetapresentacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tarjetapresentacion.ui.theme.TarjetaPresentacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TarjetaPresentacionTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF0D47A1)), // fondo azul oscuro
                    color = Color.Transparent
                ) {
                    TarjetaPresentacion(
                        nombre = "Carlos Vargas",
                        cargo = "Desarrollador Android",
                        correo = "carlosd.vargasg@utadeo.com",
                        telefono = "+57 300 123 4567",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
fun TarjetaPresentacion(
    nombre: String,
    cargo: String,
    correo: String,
    telefono: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar circular
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color(0xFF1976D2)), // azul claro
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = nombre
                    .split(" ")
                    .mapNotNull { it.firstOrNull()?.toString() }
                    .take(2)
                    .joinToString(""),
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Nombre
        Text(
            text = nombre,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        // Cargo
        Text(
            text = cargo,
            fontSize = 18.sp,
            color = Color(0xFFBBDEFB)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Tarjeta de contacto
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("📧 $correo", fontSize = 16.sp, color = Color.DarkGray)
                Text("📞 $telefono", fontSize = 16.sp, color = Color.DarkGray)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TarjetaPresentacionPreview() {
    TarjetaPresentacionTheme {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF0D47A1)),
            color = Color.Transparent
        ) {
            TarjetaPresentacion(
                nombre = "Carlos Vargas",
                cargo = "Desarrollador Android",
                correo = "carlosd.vargasg@utadeo.edu.co",
                telefono = "+57 300 123 4567",
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
