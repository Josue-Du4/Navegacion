package duran.josue.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import duran.josue.navegacion.ui.screens.DetailScreen
import duran.josue.navegacion.ui.screens.PantallaPrincipal
import duran.josue.navegacion.ui.theme.NavegacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacionTheme {
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = "main",
                    ) {
                        composable("main") { PantallaPrincipal(navController) }
                        composable ("detail"){ DetailScreen(navController) }
                    }
            }
        }
    }
}

