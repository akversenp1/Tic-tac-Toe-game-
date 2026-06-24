package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import kotlinx.coroutines.delay

@Serializable
object SplashRoute

@Serializable
object AuthRoute

@Serializable
object HomeRoute

@Serializable
object GameRoute

@Serializable
object ProfileRoute

@Serializable
object LeaderboardRoute

@Serializable
object FriendsRoute

@Serializable
object ShopRoute

@Serializable
object TournamentsRoute

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = SplashRoute) {
        composable<SplashRoute> {
            SplashScreen(onSplashFinished = {
                navController.navigate(AuthRoute) {
                    popUpTo(SplashRoute) { inclusive = true }
                }
            })
        }
        composable<AuthRoute> {
            AuthScreen(onLoginSuccess = {
                navController.navigate(HomeRoute) {
                    popUpTo(AuthRoute) { inclusive = true }
                }
            })
        }
        composable<HomeRoute> {
            HomeScreen(
                onNavigateToGame = { navController.navigate(GameRoute) },
                onNavigateToProfile = { navController.navigate(ProfileRoute) },
                onNavigateToLeaderboard = { navController.navigate(LeaderboardRoute) },
                onNavigateToFriends = { navController.navigate(FriendsRoute) },
                onNavigateToShop = { navController.navigate(ShopRoute) },
                onNavigateToTournaments = { navController.navigate(TournamentsRoute) }
            )
        }
        composable<GameRoute> {
            GameScreen(onNavigateBack = { navController.navigateUp() })
        }
        composable<ProfileRoute> {
            ProfileScreen(onNavigateBack = { navController.navigateUp() })
        }
        composable<LeaderboardRoute> {
            LeaderboardScreen(onNavigateBack = { navController.navigateUp() })
        }
        composable<FriendsRoute> {
            FriendsScreen(onNavigateBack = { navController.navigateUp() })
        }
        composable<ShopRoute> {
            ShopScreen(onNavigateBack = { navController.navigateUp() })
        }
        composable<TournamentsRoute> {
            TournamentsScreen(onNavigateBack = { navController.navigateUp() })
        }
    }
}
