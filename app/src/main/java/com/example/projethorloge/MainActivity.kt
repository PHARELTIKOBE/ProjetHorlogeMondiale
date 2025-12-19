package com.example.projethorloge

import Globe3D
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.projethorloge.ui.theme.ProjetHorlogeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjetHorlogeTheme {
                    //Heure()
                   Globe3D()
            }
        }
    }
}



@Composable
fun Time(){
    //State pour stocker le texte de de l'heure
    val heure = remember{ mutableStateOf("") }
    //Mise à jour périodique coroutine
    LaunchedEffect(Unit) {
        while(true){
            val formatter = java.text.SimpleDateFormat("HH:mm:ss",java.util.Locale.getDefault())
            val timeString = formatter.format(java.util.Date())
            heure.value = timeString

            //Pause d'une seconde avant la prochaine  mise à jour
            kotlinx.coroutines.delay(1000)
        }
    }
    //Affichage du texte à l'écran
    Text(text = heure.value, fontWeight = FontWeight.Bold, fontFamily = FontFamily.Serif)
}
@Composable
fun Heure(){
    Column(modifier = Modifier.padding(12.dp)
        .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Heure Locale Mondiale",fontWeight = FontWeight.Bold, fontFamily = FontFamily.SansSerif)
        Time()
    }
}


@Preview(widthDp = 300 , heightDp =600)
@Composable
fun HeurePreview(){
    Surface {
        Heure()
    }
}