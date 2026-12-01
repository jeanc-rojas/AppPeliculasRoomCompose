package com.example.apppeliculasroomcompose.presentacion

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.apppeliculasroomcompose.data.PeliculaDatabase
import com.example.apppeliculasroomcompose.viewmodel.PeliculaViewModel
import com.example.apppeliculasroomcompose.viewmodel.PeliculaViewModelFactory
import kotlinx.coroutines.launch

// Menú principal con drawer, barra superior y grafo de navegación.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuPrincipal() {
    val context = LocalContext.current.applicationContext
    val navController = rememberNavController()
    val viewModel: PeliculaViewModel = viewModel(
        factory = PeliculaViewModelFactory(PeliculaDatabase.obtenerInstancia(context).peliculaDao())
    )
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val entrada by navController.currentBackStackEntryAsState()
    val rutaActual = entrada?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                NavigationDrawerItem(
                    label = { Text("Películas (CRUD)") },
                    selected = rutaActual == "inicio",
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("inicio") {
                            launchSingleTop = true
                            popUpTo("inicio")
                        }
                    }
                )

                NavigationDrawerItem(
                    label = { Text("Buscar por año") },
                    selected = rutaActual == "buscar",
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("buscar") {
                            launchSingleTop = true
                            popUpTo("inicio")
                        }
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Mis Películas") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(
                                imageVector = Icons.Filled.Menu,
                                contentDescription = "Abrir menú"
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            AppNavigation(navController, viewModel, Modifier.padding(innerPadding))
        }
    }
}
