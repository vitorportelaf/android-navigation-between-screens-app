package lucascsalles.com.github.android__navigation_between_screens_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import lucascsalles.com.github.android__navigation_between_screens_app.ui.theme.NavigationbetweenscreensappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationbetweenscreensappTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->   //Inner padding serve para criar um padding(espaçamento) para itens não ficarem sobrepostos por cameras que ficam dentro da tela (xiaomi 12 lite) por exemplo.

                }
            }
        }
    }
}

