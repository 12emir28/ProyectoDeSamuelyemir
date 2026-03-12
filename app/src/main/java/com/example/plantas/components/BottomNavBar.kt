package com.example.plantas.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.plantas.ui.navigation.Screen

@Composable
fun BottomNavBar(navController: NavController) {

    val items = listOf(
        Triple(Screen.Home,      Icons.Filled.Home,         "Inicio"),
        Triple(Screen.Catalog,   Icons.Filled.MenuBook,     "Catálogo"),
        Triple(Screen.Symptoms,  Icons.Filled.MedicalServices, "Síntomas"),
        Triple(Screen.Remedies,  Icons.Filled.Science,      "Remedios"),
        Triple(Screen.Favorites, Icons.Filled.Favorite,     "Favoritas"),
    )

    val backStack by navController.currentBackStackEntryAsState()
    val current   = backStack?.destination?.route

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        items.forEach { (screen, icon, label) ->
            NavigationBarItem(
                selected = current == screen.route,
                onClick  = {
                    navController.navigate(screen.route) {
                        popUpTo(Screen.Home.route) { saveState = true }
                        launchSingleTop = true
                        restoreState    = true
                    }
                },
                icon  = { Icon(icon, contentDescription = label) },
                label = { Text(label, style = MaterialTheme.typography.labelSmall) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor   = MaterialTheme.colorScheme.onSecondaryContainer,
                    selectedTextColor   = MaterialTheme.colorScheme.onSecondaryContainer,
                    indicatorColor      = MaterialTheme.colorScheme.secondaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            )
        }
    }
}