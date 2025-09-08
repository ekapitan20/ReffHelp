package com.example.reffhelp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.reffhelp.ui.match_new.NewMatchScreen
import com.example.reffhelp.ui.theme.home.HomeScreen
import com.example.reffhelp.ui.match_new.NewMatchScreen
import com.example.reffhelp.ui.theme.matches.MatchesScreen
import com.example.reffhelp.ui.theme.finance.FinanceScreen
import com.example.reffhelp.ui.theme.details.MatchDetailsScreen

@Composable
fun AppNavGraph(nav: NavHostController) {
    NavHost(navController = nav, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onNewMatch = { nav.navigate(Routes.MATCH_NEW) },
                onMyMatches = { nav.navigate(Routes.MATCHES) },
                onFinance = { nav.navigate(Routes.FINANCE) }
            )
        }
        composable(Routes.MATCH_NEW) {
            NewMatchScreen(onSaved = { newId ->
                nav.navigate("match_details/$newId")
            }, onBack = { nav.popBackStack() })
        }
        composable(Routes.MATCHES) {
            MatchesScreen(onOpenDetails = { id -> nav.navigate("match_details/$id") },
                onBack = { nav.popBackStack() })
        }
        composable(Routes.FINANCE) {
            FinanceScreen(onBack = { nav.popBackStack() })
        }
        composable(Routes.MATCH_DETAILS) { backStack ->
            val id = backStack.arguments?.getString("id")?.toLongOrNull()
            MatchDetailsScreen(matchId = id, onBack = { nav.popBackStack() })
        }
    }
}
