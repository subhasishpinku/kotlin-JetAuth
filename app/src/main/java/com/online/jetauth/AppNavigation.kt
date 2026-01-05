package com.online.jetauth

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.online.jetauth.auth.ui.LoginView
import com.online.jetauth.forgotpass.ui.ForgotPasswordView
import com.online.jetauth.home.ui.HomeView
import com.online.jetauth.register.ui.RegisterView

// -------- Routes ----------
sealed class NavDestinations(val route: String) {
    object Login : NavDestinations("login")
    object Register : NavDestinations("register")
    object ForgotPassword : NavDestinations("forgot_password")
    object Home : NavDestinations("home")
}

// -------- App Navigator ----------
@Composable
fun AppNavigator(
    navController: NavHostController,
    authState: AuthState,
) {
    val startDestination = when (authState) {
        AuthState.Authenticated -> NavDestinations.Home.route
        AuthState.Unauthenticated -> NavDestinations.Login.route
        AuthState.Loading -> TODO()
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
    ) {

        // ---------- LOGIN ----------
        composable(NavDestinations.Login.route) {
            LoginView(
                onLoginSuccess = {
                    navController.navigate(NavDestinations.Home.route) {
                        popUpTo(NavDestinations.Login.route) { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate(NavDestinations.Register.route)
                },
                onForgotPasswordClick = {
                    navController.navigate(NavDestinations.ForgotPassword.route)
                },
            )
        }

        // ---------- REGISTER ----------
        composable(NavDestinations.Register.route) {
            RegisterView(
                onSuccess = {
                    // After successful registration → go back to Login
                    navController.popBackStack(
                        NavDestinations.Login.route,
                        inclusive = false,
                    )
                },
            )
        }

        // ---------- FORGOT PASSWORD ----------
        composable(NavDestinations.ForgotPassword.route) {
            ForgotPasswordView()
        }

        // ---------- HOME ----------
        composable(NavDestinations.Home.route) {
            HomeView(
                onLoggedOut = {
                    navController.navigate(NavDestinations.Login.route) {
                        popUpTo(0) // Clear full back stack
                    }
                },
            )
        }
    }
}
