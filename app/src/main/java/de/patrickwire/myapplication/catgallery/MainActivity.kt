package de.patrickwire.myapplication.catgallery

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import de.patrickwire.myapplication.catgallery.ui.theme.CATGalleryTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CATGalleryTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    CatScreen()
                }
            }
        }
    }
}




@Composable
fun CatGallery(name: String, modifier: Modifier = Modifier) {
    val names = listOf("Luna", "Milo", "Bella")

    LaunchedEffect(Unit) {
        val result = APIClient.catApi.getCats()
        println(result.first().url)
    }
    LazyColumn { items(names) {
        Text("🐱 $it", Modifier.padding(16.dp)) }
    }
}

