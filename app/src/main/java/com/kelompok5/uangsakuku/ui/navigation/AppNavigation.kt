package com.kelompok5.uangsakuku.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kelompok5.uangsakuku.ui.detail.DetailScreen
import com.kelompok5.uangsakuku.ui.form.FormScreen
import com.kelompok5.uangsakuku.ui.home.HomeScreen
import com.kelompok5.uangsakuku.ui.settings.SettingsScreen

object Routes {
    const val ARG_ID = "id"

    const val HOME = "home"
    const val SETTINGS = "pengaturan"
    const val DETAIL_ROUTE = "detail/{$ARG_ID}"
    const val FORM_ROUTE = "form?$ARG_ID={$ARG_ID}"

    fun detail(id: Int) = "detail/$id"

    /** Tanpa id = tambah baru, dengan id = ubah. */
    fun form(id: Int? = null) = if (id == null) "form" else "form?$ARG_ID=$id"
}

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onTambah = { navController.navigate(Routes.form()) },
                onDetail = { id -> navController.navigate(Routes.detail(id)) },
                onPengaturan = { navController.navigate(Routes.SETTINGS) }
            )
        }

        composable(
            route = Routes.DETAIL_ROUTE,
            arguments = listOf(navArgument(Routes.ARG_ID) { type = NavType.IntType })
        ) {
            DetailScreen(
                onKembali = { navController.popBackStack() },
                onUbah = { id -> navController.navigate(Routes.form(id)) }
            )
        }

        composable(
            route = Routes.FORM_ROUTE,
            arguments = listOf(
                navArgument(Routes.ARG_ID) {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) {
            FormScreen(onKembali = { navController.popBackStack() })
        }

        composable(Routes.SETTINGS) {
            SettingsScreen(onKembali = { navController.popBackStack() })
        }
    }
}
