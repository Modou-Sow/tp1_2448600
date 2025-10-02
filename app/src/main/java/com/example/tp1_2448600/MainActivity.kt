package com.example.tp1_2448600

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tp1_2448600.ui.theme.Tp1_2448600Theme
import kotlinx.coroutines.selects.select
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Tp1_2448600Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CarteJeu(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarteJeu(modifier: Modifier = Modifier) {
    Column(modifier = Modifier
        .fillMaxSize()
        .background(colorResource(R.color.teal_200))
    ) {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = "Lanceur de Des",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                )
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colorResource(R.color.black),
                titleContentColor = Color.Red
            )
        )
        Button(
            onClick = {
                Log.d("Bienvenue", "Button")
            },
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.black),
                contentColor = Color.White
            )

        ) {
            Text(
                text = "Lancer",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Pour le choix du Radio Boutton
        val (dice, setDice) = remember { mutableStateOf(1) }
        CHoixRadioButton(
            value = dice,
            onValueChange = {
                setDice(it)
                Log.d("Des", "Nombre de dés sélectionné: $it")
            }
        )

        // Pour le choix des faces
        val (faces, setFaces) = remember { mutableStateOf(2) }
        ChoixFace(
            selection = faces,
            onValueSelection = {
                setFaces(it)
                Log.d("Des", "Nombre de faces Selectionne : $it")
            }
        )

        // Pour le trie
        val (trie, setTrie) = remember { mutableStateOf(OptionTrie.RIEN) }
        SelctionDeTrie(
            selection = trie,
            onValueSelection = {
                setTrie(it)
                Log.d("App", "Trie selectionne : $it")
            }
        )

        // affichage des resultats
        AffichageResultats(
            resultats = listOf(3, 5, 2),
            somme = 20
        )
    }
}

//// ***************** Pour le Choix entre 1-6 ************** ////
@Composable
fun CHoixRadioButton(
    // La fonction onchange recoit un enier  puis reagie
    value: Int,
    onValueChange: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Nombre de dés",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            (1..3).forEach { n ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = value == n,
                        onClick = {
                            onValueChange(n)
                        }
                    )
                    Text(
                        text = n.toString()
                    )
                }
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        )
        {
            (4..6).forEach { n ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = value == n,
                        onClick = {
                            onValueChange(n)
                        }
                    )
                    Text(
                        text = n.toString()
                    )
                }
            }
        }
    }
}

@Composable
fun ChoixFace(
    selection: Int,
    onValueSelection: (Int) -> Unit
) {
    //val options = listOf(4, 6, 8, 10, 12)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(
            text = "Nombre de faces",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(1.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(4, 6, 8).forEach { f ->
                RadioButton(
                    // les parametres
                    selected = selection == f,
                    onClick = {
                        onValueSelection(f)
                    }
                )
                Text(
                    text = "d$f"
                )
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(1.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf(10,12,20).forEach { f ->
                RadioButton(
                    // les parametres
                    selected = selection == f,
                    onClick = {
                        onValueSelection(f)
                    }
                )
                Text(
                    text = "d$f"
                )
            }
        }

    }
}

//// *********** Pour le tri des des ************* ////

enum class OptionTrie {
    RIEN, DESC, ASCD
}

@Composable
fun SelctionDeTrie(
    selection: OptionTrie,
    onValueSelection: (OptionTrie) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "Option de trie",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Cas pour le aucun
            RadioButton(
                selected = selection == OptionTrie.RIEN,
                onClick = { onValueSelection(OptionTrie.RIEN) }

            )
            Text(
                text = " Aucun"
            )

            // Cas croissant
            RadioButton(
                selected = selection == OptionTrie.ASCD,
                onClick = { onValueSelection(OptionTrie.ASCD) }
            )
            Text(
                text = " Croissant"
            )

            // Cas decroissant
            RadioButton(
                selected = selection == OptionTrie.DESC,
                onClick = { onValueSelection(OptionTrie.DESC) }
            )
            Text(
                text = " Decroissant"
            )
        }
    }
}

//// ************** Pour le Resultat ************ ////
@Composable
fun AffichageResultats(
    // les variables
    resultats: List<Int>,
    somme: Int,
    modifier: Modifier = Modifier
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Resultats", fontWeight = FontWeight.SemiBold)
            Text("Valeurs : ${resultats.joinToString(" , ")}")
            Text("Somme : $somme", fontWeight = FontWeight.Medium)

            Image(
                painter = painterResource(id =R.drawable.r),
                contentDescription = "de",
                modifier = Modifier.size(64.dp)
            )
            Text(
                text = "Premier image"
            )
        }
    }
}