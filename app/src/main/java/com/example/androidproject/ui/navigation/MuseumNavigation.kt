package com.example.androidproject.ui.navigation

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.androidproject.NotificationReceiver
import com.example.androidproject.di.FilterBadgeCache
import com.example.androidproject.ui.screens.ArtworkDetailScreen
import com.example.androidproject.ui.screens.ArtworkListScreen
import com.example.profile.ui.screens.EditProfileScreen
import com.example.androidproject.ui.screens.FavoritesScreen
import com.example.androidproject.ui.screens.FilterScreen
import com.example.profile.ui.screens.ProfileScreen
import com.example.androidproject.viewmodel.MuseumViewModel
import com.example.profile.viewmodel.ProfileViewModel
import java.util.Calendar

object Routes {
    const val COLLECTION = "collection"
    const val SEARCH = "search"
    const val FAVORITES = "favorites"
    const val ARTWORK_DETAIL_BASE = "artwork_detail"
    const val ARTWORK_DETAIL = "$ARTWORK_DETAIL_BASE/{objectId}"
    const val ARG_OBJECT_ID = "objectId"
    const val PROFILE = "profile"
    const val EDIT_PROFILE = "edit_profile"
}

object AnimationConstants {
    const val DURATION_SHORT = 200
}

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Collection : BottomNavItem(Routes.COLLECTION, Icons.AutoMirrored.Filled.List, "Коллекция")
    object Search : BottomNavItem(Routes.SEARCH, Icons.Default.Search, "Поиск")
    object Favorites : BottomNavItem(Routes.FAVORITES, Icons.Default.Favorite, "Избранное")
    object Profile : BottomNavItem(Routes.PROFILE, Icons.Default.Person, "Профиль")
}

val bottomNavItems = listOf(BottomNavItem.Collection, BottomNavItem.Search, BottomNavItem.Favorites, BottomNavItem.Profile)
@Composable
fun MainScreen(factory: ViewModelProvider.Factory) {
    val navController = rememberNavController()
    val viewModel: MuseumViewModel = viewModel(factory = factory)
    val profileViewModel: ProfileViewModel = viewModel(factory = factory)

    Scaffold(
        bottomBar = { BottomNavigationBar(navController, viewModel.filterBadgeCache) }
    ) { innerPadding ->
        val tabRoutes = bottomNavItems.map { it.route }
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Collection.route,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding()),

            enterTransition = {
                slideInHorizontally(
                    initialOffsetX = { fullWidth -> fullWidth },
                    animationSpec = tween(AnimationConstants.DURATION_SHORT)
                )
            },
            exitTransition = {
                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> -fullWidth },
                    animationSpec = tween(AnimationConstants.DURATION_SHORT)
                )
            },

            popEnterTransition = {
                val isTabSwitch = tabRoutes.contains(initialState.destination.route) &&
                        tabRoutes.contains(targetState.destination.route)

                slideInHorizontally(
                    initialOffsetX = { fullWidth -> if (isTabSwitch) fullWidth else -fullWidth },
                    animationSpec = tween(AnimationConstants.DURATION_SHORT)
                )
            },
            popExitTransition = {
                val isTabSwitch = tabRoutes.contains(initialState.destination.route) &&
                        tabRoutes.contains(targetState.destination.route)

                slideOutHorizontally(
                    targetOffsetX = { fullWidth -> if (isTabSwitch) -fullWidth else fullWidth },
                    animationSpec = tween(AnimationConstants.DURATION_SHORT)
                )
            }
        ) {
            composable(BottomNavItem.Collection.route) {
                ArtworkListScreen(viewModel, onArtworkClick = { id ->
                    navController.navigate("${Routes.ARTWORK_DETAIL_BASE}/$id")
                })
            }

            composable(BottomNavItem.Search.route) {
                FilterScreen(viewModel, onNavigateBack = {
                    navController.navigate(BottomNavItem.Collection.route) {
                        popUpTo(navController.graph.startDestinationId)
                        launchSingleTop = true
                    }
                })
            }

            composable(BottomNavItem.Favorites.route) {
                FavoritesScreen(viewModel, navController)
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
            composable(BottomNavItem.Profile.route) {
                ProfileScreen(
                    viewModel = profileViewModel,
                    onEditClick = { navController.navigate(Routes.EDIT_PROFILE) }
                )
            }

            composable(Routes.EDIT_PROFILE) {
                val context = LocalContext.current
                EditProfileScreen(
                    viewModel = profileViewModel,
                    onNavigateBack = { navController.popBackStack() },
                    onScheduleNotification = { time, name ->
                        scheduleNotification(context, time, name)
                    }
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(navController: NavHostController, badgeCache: FilterBadgeCache) {
    val isBadgeVisible by badgeCache.isBadgeVisible.collectAsState()

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        val activeRoute = if (currentRoute?.startsWith(Routes.ARTWORK_DETAIL_BASE) == true) {
            navController.previousBackStackEntry?.destination?.route ?: BottomNavItem.Collection.route
        } else {
            currentRoute
        }

        bottomNavItems.forEach { item ->
            val isSelected = activeRoute == item.route

            NavigationBarItem(
                icon = {
                    if (item.route == BottomNavItem.Search.route && isBadgeVisible) {
                        BadgedBox(badge = { Badge() }) {
                            Icon(item.icon, contentDescription = item.label)
                        }
                    } else {
                        Icon(item.icon, contentDescription = item.label)
                    }
                },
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

private fun scheduleNotification(context: Context, time: String, userName: String) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    val intent = Intent(context, NotificationReceiver::class.java).apply {
        putExtra("NAME", userName)
    }

    val pendingIntent = PendingIntent.getBroadcast(
        context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val parts = time.split(":")
    if (parts.size != 2) return
    val hour = parts[0].toIntOrNull() ?: return
    val minute = parts[1].toIntOrNull() ?: return

    val calendar = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, hour)
        set(Calendar.MINUTE, minute)
        set(Calendar.SECOND, 0)
    }

    try {
        alarmManager.setExact(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            pendingIntent
        )
    } catch (_: SecurityException) {
    }
}