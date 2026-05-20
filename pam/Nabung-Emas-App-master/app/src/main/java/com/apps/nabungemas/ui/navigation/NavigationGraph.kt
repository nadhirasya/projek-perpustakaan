// NavigationGraph.kt
package com.apps.nabungemas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.apps.nabungemas.ui.about.AboutScreen
import com.apps.nabungemas.ui.auth.LoginScreen
import com.apps.nabungemas.ui.auth.RegisterScreen
import com.apps.nabungemas.ui.graph.GraphScreen
import com.apps.nabungemas.ui.home.HomeScreen
import com.apps.nabungemas.ui.profile.ProfileScreen
import com.apps.nabungemas.ui.saving.AddSavingScreen
import com.apps.nabungemas.ui.saving.SavingScreen
import com.apps.nabungemas.ui.splash.SplashScreen
import com.apps.nabungemas.ui.transaction.AddTransactionScreen
import com.apps.nabungemas.ui.transaction.TransactionScreen

@Composable
fun NavigationGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = NavItem.Splash.route,
        modifier = modifier
    ) {
        composable(route = NavItem.Profile.route) {   // ← tambahkan ini
            ProfileScreen(navController = navController)
        }
        composable(route = NavItem.Splash.route) {
            SplashScreen(navController = navController)
        }
        // ── AUTH ──────────────────────────────────────────────────────────────
        composable(route = NavItem.Login.route) {           // ← BARU
            LoginScreen(navController = navController)
        }
        composable(route = NavItem.Register.route) {        // ← BARU
            RegisterScreen(navController = navController)
        }
        // ── MAIN ─────────────────────────────────────────────────────────────
        composable(route = NavItem.Home.route) {
            HomeScreen(navigateToAddTransaction = { navController.navigate(NavItem.AddTransaction.route) })
        }
        composable(route = NavItem.Transaction.route) {
            TransactionScreen(navigateToAddTransaction = { navController.navigate(NavItem.AddTransaction.route) })
        }
        composable(route = NavItem.Graph.route) {
            GraphScreen()
        }
        composable(route = NavItem.Saving.route) {
            SavingScreen(navigateToAddSaving = { navController.navigate(NavItem.AddSaving.route) })
        }
        composable(route = NavItem.About.route) {
            AboutScreen()
        }
        composable(route = NavItem.AddTransaction.route) {
            AddTransactionScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(route = NavItem.AddSaving.route) {
            AddSavingScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
    }
}
