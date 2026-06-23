package com.example.saludify.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.saludify.presentation.screens.login.LoginScreen
import com.example.saludify.presentation.screens.main.MainScreen
import com.example.saludify.presentation.screens.profile.ProfileScreen
import com.example.saludify.presentation.screens.register.RegisterScreen
import com.example.saludify.presentation.screens.splash.SplashScreen
import com.example.saludify.presentation.screens.welcome.WelcomeScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Splash.route
    ) {

        composable(
            Routes.Splash.route
        ) {

            SplashScreen(

                onFinish = {

                    navController.navigate(
                        Routes.Welcome.route
                    ) {

                        popUpTo(
                            Routes.Splash.route
                        ) {
                            inclusive = true
                        }

                    }

                }

            )

        }

        composable(
            Routes.Welcome.route
        ) {

            WelcomeScreen(

                onAfiliadoClick = {

                    navController.navigate(
                        Routes.Login.route
                    )

                },

                onNuevoAfiliadoClick = {

                    navController.navigate(
                        Routes.Register.route
                    )

                }

            )

        }

        composable(
            Routes.Login.route
        ) {

            LoginScreen(

                onLoginSuccess = {

                    navController.navigate(
                        Routes.Main.route
                    ) {

                        popUpTo(
                            Routes.Login.route
                        ) {
                            inclusive = true
                        }

                    }

                }

            )

        }

        composable(
            Routes.Register.route
        ) {

            RegisterScreen()

        }

        composable(
            Routes.Main.route
        ) {

            MainScreen()

        }

        composable(
            Routes.Profile.route
        ) {

            ProfileScreen()

        }
    }
}