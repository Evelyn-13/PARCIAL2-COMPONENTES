package com.example.parcial2.ui.navigations

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.parcial2.ui.screens.AddExpenseScreen
import com.example.parcial2.ui.screens.CategoriesScreen
import com.example.parcial2.ui.screens.CreateTripScreen
import com.example.parcial2.ui.screens.TripDetailScreen
import com.example.parcial2.viewmodel.TripViewModel
import com.example.parcial2.ui.screens.TripListScreen
object Routes {
    const val TRIPS = "trips"
    const val CREATE_TRIP = "create_trip"
    const val TRIP_DETAIL = "trip/{tripId}"
    const val ADD_EXPENSE = "add_expense/{tripId}"
    const val CATEGORIES = "categories"

    fun tripDetail(id: Int) = "trip/$id"
    fun addExpense(id: Int) = "add_expense/$id"
}

@Composable
fun AppNavigation(vm: TripViewModel = viewModel()) {
    val navController = rememberNavController()
    val tripArg = listOf(navArgument("tripId") { type = NavType.IntType })

    NavHost(navController = navController, startDestination = Routes.TRIPS) {

        composable(Routes.TRIPS) {
            TripListScreen(
                vm = vm,
                onTripClick = { navController.navigate(Routes.tripDetail(it)) },
                onCreateTrip = { navController.navigate(Routes.CREATE_TRIP) },
                onCategories = { navController.navigate(Routes.CATEGORIES) }
            )
        }

        composable(Routes.CREATE_TRIP) {
            CreateTripScreen(
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.TRIP_DETAIL, arguments = tripArg) { entry ->
            val tripId = entry.arguments?.getInt("tripId") ?: 0
            TripDetailScreen(
                vm = vm,
                tripId = tripId,
                onBack = { navController.popBackStack() },
                onAddExpense = { navController.navigate(Routes.addExpense(tripId)) }
            )
        }

        composable(Routes.ADD_EXPENSE, arguments = tripArg) { entry ->
            val tripId = entry.arguments?.getInt("tripId") ?: 0
            AddExpenseScreen(
                vm = vm,
                tripId = tripId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.CATEGORIES) {
            CategoriesScreen(
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }
    }
}