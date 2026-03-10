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
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import lucascsalles.com.github.android__navigation_between_screens_app.screens.LoginScreen
import lucascsalles.com.github.android__navigation_between_screens_app.screens.MenuScreen
import lucascsalles.com.github.android__navigation_between_screens_app.screens.PedidosScreen
import lucascsalles.com.github.android__navigation_between_screens_app.screens.PerfilScreen
import lucascsalles.com.github.android__navigation_between_screens_app.ui.theme.NavigationbetweenscreensappTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationbetweenscreensappTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->   //Inner padding serve para criar um padding(espaçamento) para itens não ficarem sobrepostos por cameras que ficam dentro da tela (xiaomi 12 lite) por exemplo.
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "login",
                    ) {
                        composable(route = "login") {
                            LoginScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "menu") {
                            MenuScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "pedidos") {
                            PedidosScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                        composable(route = "perfil") {
                            PerfilScreen(modifier = Modifier.padding(innerPadding), navController)
                        }
                    }
                }
            }
        }
    }
}

