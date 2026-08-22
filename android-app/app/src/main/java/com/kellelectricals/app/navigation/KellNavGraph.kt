package com.kellelectricals.app.navigation

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kellelectricals.app.ui.screens.BookingConfirmedScreen
import com.kellelectricals.app.ui.screens.ClientSignInScreen
import com.kellelectricals.app.ui.screens.CreateAccountScreen
import com.kellelectricals.app.ui.screens.HomeScreen
import com.kellelectricals.app.ui.screens.JobDetailScreen
import com.kellelectricals.app.ui.screens.JobQueueScreen
import com.kellelectricals.app.ui.screens.RoleSelectScreen
import com.kellelectricals.app.ui.screens.ScheduleScreen
import com.kellelectricals.app.ui.screens.ServiceDetailScreen
import com.kellelectricals.app.ui.screens.SplashScreen
import com.kellelectricals.app.ui.screens.TechnicianSignInScreen
import com.kellelectricals.app.ui.screens.VerifyOtpScreen

private fun dial(context: Context, number: String) {
    context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))
}

@Composable
fun KellNavGraph(navController: NavHostController = rememberNavController()) {
    val context = LocalContext.current

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen(
                onContinue = {
                    navController.navigate(Routes.RoleSelect) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.RoleSelect) {
            RoleSelectScreen(
                onClient = { navController.navigate(Routes.ClientSignIn) },
                onTechnician = { navController.navigate(Routes.TechnicianSignIn) },
            )
        }
        composable(Routes.ClientSignIn) {
            ClientSignInScreen(
                onSignIn = { navController.navigate(Routes.VerifyOtp) },
                onCreateAccount = { navController.navigate(Routes.CreateAccount) },
                onCallSupport = { dial(context, "+2348140205895") },
            )
        }
        composable(Routes.CreateAccount) {
            CreateAccountScreen(
                onCreate = { navController.navigate(Routes.VerifyOtp) },
            )
        }
        composable(Routes.VerifyOtp) {
            VerifyOtpScreen(
                onVerified = {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.RoleSelect) { inclusive = false }
                    }
                },
                onResend = {},
            )
        }
        composable(Routes.TechnicianSignIn) {
            TechnicianSignInScreen(
                onSignIn = {
                    navController.navigate(Routes.JobQueue) {
                        popUpTo(Routes.RoleSelect) { inclusive = false }
                    }
                },
            )
        }
        composable(Routes.Home) {
            HomeScreen(
                onServiceClick = { navController.navigate(Routes.ServiceDetail) },
                onSeeAllServices = {},
                onCallEmergency = { dial(context, "+2348140205895") },
            )
        }
        composable(Routes.ServiceDetail) {
            ServiceDetailScreen(
                onBook = { navController.navigate(Routes.Schedule) },
            )
        }
        composable(Routes.Schedule) {
            ScheduleScreen(
                onConfirm = { navController.navigate(Routes.BookingConfirmed) },
            )
        }
        composable(Routes.BookingConfirmed) {
            BookingConfirmedScreen(
                onViewBooking = {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Home) { inclusive = true }
                    }
                },
                onBackHome = {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Home) { inclusive = true }
                    }
                },
            )
        }
        composable(Routes.JobQueue) {
            JobQueueScreen(
                onAcceptFirstJob = {},
                onJobDetail = { navController.navigate(Routes.JobDetail) },
            )
        }
        composable(Routes.JobDetail) {
            JobDetailScreen(
                onAccept = { navController.popBackStack() },
                onDecline = { navController.popBackStack() },
                onCallClient = { dial(context, "+234803") },
            )
        }
    }
}
