package com.elijah.elijahapp.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.elijah.elijahapp.ui.theme.screens.Home.Homescreen
import com.elijah.elijahapp.ui.theme.screens.cards.cardscreen
import com.elijah.elijahapp.ui.theme.screens.dashboard.DashboardScreen
import com.elijah.elijahapp.ui.theme.screens.intent.IntentScreen
import com.elijah.elijahapp.ui.theme.screens.login.Loginscreen
import com.elijah.elijahapp.ui.theme.screens.register.Registerscreen
import com.elijah.elijahapp.ui.theme.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        modifier = modifier,
        startDestination = startDestination
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_HOME) {
            Homescreen(navController = navController)
        }
        composable(ROUTE_LOGIN) {
            Loginscreen(navController = navController)
        }
        composable(ROUTE_REGISTER) {
            Registerscreen(navController = navController)
        }
        composable(ROUTE_INTENT) {
            IntentScreen(navController = navController)
        }
        composable(ROUTE_CARD) {
            cardscreen(navController = navController)
        }
        composable(ROUTE_DASHBOARD) {
            DashboardScreen(navController = navController)
        }
    }
}
