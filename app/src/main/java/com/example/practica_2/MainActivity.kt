package com.example.practica_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practica_2.ui.theme.Practica_2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practica_2Theme {
                MainScreen()

            }
        }
    }
}
//Carta para mostrar detalle de Usuario
@Composable
fun UserCard(nombre: String,descripcion: String,imagen: Int, onFollowClick: () -> Unit){
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier
            .padding(all = 16.dp)
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            //Imagen de perfil
            Image(
                painter = painterResource(id = imagen),
                contentDescription = "Foto perfil de $nombre",
                modifier = Modifier
                    .size(size = 78.dp)
                    .clip(CircleShape) //Hace la imagen redonda
            )
            Spacer(modifier = Modifier.width(18.dp))

            //Texto (nombre y descripcion)
            Column(
                modifier = Modifier.weight(1f)//Ocupo todo el espacio disponible
            ) {
                Text(
                    text = nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            //Agrego un boton
            Button(onClick = onFollowClick) {
                Text(text = "Seguir")//Texto de boton
            }
        }
    }
}

@Composable
fun MainScreen(){
    Column {
        UserCard(
            nombre = "Nicolas",
            descripcion = "Quiero puro irme a mi pueblo",
            imagen = R.drawable.perfil,
            onFollowClick = {/*Accion a seguir*/}
        )
        UserCard(
            nombre = "Jaime",
            descripcion = "Persona en estado de Sicosis",
            imagen = R.drawable.perfil2,
            onFollowClick = {/*Accion a seguir*/}
        )
    }
}

//Para ver diseño en tiempo de desarrollo
@Preview(showBackground = true)
@Composable
fun PreviwMainScreen(){
    MainScreen()
}