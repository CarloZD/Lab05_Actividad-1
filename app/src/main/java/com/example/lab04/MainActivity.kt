package com.example.lab04

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab04.ui.theme.Lab04Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Registro_rapido()


        }
    }
}
@Composable
fun Registro_rapido(){
    var _nombre by remember { mutableStateOf("") }
    var _correo by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(false) }
    var resultado by remember { mutableStateOf("") }

    //Vista
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

        ){
        //titulo
        Text(
            text = "\uD83D\uDCC4 Registro Rapido",
            fontSize = 24.sp,
            color = Color.Magenta,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))
        //Registro
        Text(
            text = "NOMBRE",
            fontSize = 15.sp,
            modifier = Modifier.padding(end = 225.dp, top = 10.dp)
        )
        OutlinedTextField(
            value = _nombre,
            onValueChange = {_nombre = it},
            placeholder = { Text("Ingresa tu nombre")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "CORREO",
            fontSize = 15.sp,
            modifier = Modifier.padding(end = 225.dp, top = 10.dp)
        )
        OutlinedTextField(
            value = _correo,
            onValueChange = {_correo = it},
            placeholder = { Text("ejemplo@correo.com")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
        )
        Spacer(modifier = Modifier.height(20.dp))

        Row (
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp)
        ){
            Text(
                text = "\uD83D\uDCEC Suscribirme al boletín",
                fontSize = 15.sp,
                modifier = Modifier.padding(start = 40.dp)            )
            Switch(
                checked = checked,
                onCheckedChange = {checked = it},
                modifier = Modifier.padding(start = 60.dp)
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                resultado = "Nombre: $_nombre\nCorreo: $_correo"
            }
        ) {
            Text("Registrar")
        }
        Spacer(modifier = Modifier.height(20.dp))

        //Resultados
        Card (
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            shape = RoundedCornerShape(1.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFEAE0FF) // lila claro
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "RESULTADO",
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                if (resultado.isNotEmpty()) {
                    Text(text = resultado)
                } else {
                    Text(text = "-")
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Registro_rapido()

}