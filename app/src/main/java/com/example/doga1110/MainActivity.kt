package com.example.doga1110

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.doga1110.ui.theme.Doga1110Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Doga1110Theme {
                    SzokasApp()
            }
        }
    }
}

@Composable
fun SzokasApp(){
    val szokasok = remember { mutableStateListOf<Szokas>(Szokas("futás 2km"), Szokas("2 Jaeger kiürítése"),
        Szokas("Mosás")) }
    var showDialog by remember { mutableStateOf(false) }
    var newSzokasText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Szokasok",
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            textAlign = TextAlign.Center
        )

        if (szokasok.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text("GG kész minden")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth()
            ) {
                items(szokasok) { szokas ->
                    SzokasItem(szokas = szokas,
                        onDelete = { szokasok.remove(szokas)})
                }

            }
        }

        TextField(
            value = newSzokasText,
            onValueChange = { newSzokasText = it },
            label = { Text("Szokás leírása") }
        )
        Button(
            onClick = { szokasok.add(Szokas(newSzokasText)) },


        ) {
            Text("Add")
        }




    }
}
@Composable
fun SzokasItem(szokas: Szokas, onDelete: () -> Unit) {
    var checked by remember { mutableStateOf(szokas.done) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (checked == true){
            Text("Kész  ")
        }

        Text(
            text = szokas.name,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            fontWeight = if (szokas.done) FontWeight.Light else FontWeight.Normal,
            color = if (szokas.done)
                MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
            else
                MaterialTheme.colorScheme.onBackground
        )
        Checkbox(
            checked = checked,
            onCheckedChange = {
                checked = it
                szokas.done = it
            }
        )
        IconButton(onClick = {onDelete()}) {
            Icon(Icons.Default.Delete,
                contentDescription = "")
        }
    }
}

