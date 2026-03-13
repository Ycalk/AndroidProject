package com.example.androidproject.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.androidproject.ui.screens.ArtworkDetailScreen
import com.example.androidproject.ui.screens.ArtworkListScreen
import com.example.androidproject.viewmodel.MuseumViewModel

object Routes {
    const val COLLECTION = "collection"
    const val SEARCH = "search"
    const val DEPARTMENTS = "departments"
    const val ARTWORK_DETAIL_BASE = "artwork_detail"
    const val ARTWORK_DETAIL = "$ARTWORK_DETAIL_BASE/{objectId}"
    const val ARG_OBJECT_ID = "objectId"
}

object AnimationConstants {
    const val DURATION_SHORT = 200
    const val DURATION_NORMAL = 300
}

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Collection : BottomNavItem(Routes.COLLECTION, Icons.AutoMirrored.Filled.List, "Коллекция")
    object Search : BottomNavItem(Routes.SEARCH, Icons.Default.Search, "Поиск")
    object Departments : BottomNavItem(Routes.DEPARTMENTS, Icons.Default.Home, "Отделы")
}

val bottomNavItems = listOf(BottomNavItem.Collection, BottomNavItem.Search, BottomNavItem.Departments)

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val viewModel: MuseumViewModel = viewModel()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Collection.route,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()),
            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(AnimationConstants.DURATION_NORMAL)
                ) + fadeIn(animationSpec = tween(AnimationConstants.DURATION_NORMAL))
            },
            exitTransition = {
                fadeOut(animationSpec = tween(AnimationConstants.DURATION_SHORT))
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(AnimationConstants.DURATION_SHORT))
            },
            popExitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(AnimationConstants.DURATION_NORMAL)
                ) + fadeOut(animationSpec = tween(AnimationConstants.DURATION_NORMAL))
            }
        ) {
            composable(BottomNavItem.Collection.route) {
                ArtworkListScreen(viewModel, onArtworkClick = { id ->
                    navController.navigate("${Routes.ARTWORK_DETAIL_BASE}/$id")
                })
            }

            composable(BottomNavItem.Search.route) {
                PlaceholderScreen("Поиск")
            }

            composable(BottomNavItem.Departments.route) {
                PlaceholderScreen("Отделы музея")
            }

            composable(
                route = Routes.ARTWORK_DETAIL,
                arguments = listOf(navArgument(Routes.ARG_OBJECT_ID) { type = NavType.IntType })
            ) { backStackEntry ->
                val objectId = backStackEntry.arguments?.getInt(Routes.ARG_OBJECT_ID) ?: return@composable
                ArtworkDetailScreen(
                    objectId = objectId,
                    viewModel = viewModel,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}

@Composable
fun PlaceholderScreen(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(title)
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        bottomNavItems.forEach { item ->
            val isSelected = currentRoute == item.route ||
                    (item.route == BottomNavItem.Collection.route && currentRoute?.startsWith(Routes.ARTWORK_DETAIL_BASE) == true)

            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = isSelected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            )
        }
    }
}