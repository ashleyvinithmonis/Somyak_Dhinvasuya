package com.example.somiyakharsiya

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.somiyakharsiya.ui.HymnViewModel
import com.example.somiyakharsiya.ui.screens.HymnDetailScreen
import com.example.somiyakharsiya.ui.screens.HymnListScreen
import com.example.somiyakharsiya.ui.theme.SomiyakHarsiyaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SomiyakHarsiyaTheme {
                val navController = rememberNavController()
                val viewModel: HymnViewModel = viewModel()

                NavHost(
                    navController = navController,
                    startDestination = "hymn_list",
                    enterTransition = {
                        slideInHorizontally(initialOffsetX = { it }, animationSpec = tween(300))
                    },
                    exitTransition = {
                        slideOutHorizontally(targetOffsetX = { -it }, animationSpec = tween(300))
                    },
                    popEnterTransition = {
                        slideInHorizontally(initialOffsetX = { -it }, animationSpec = tween(300))
                    },
                    popExitTransition = {
                        slideOutHorizontally(targetOffsetX = { it }, animationSpec = tween(300))
                    }
                ) {
                    composable("hymn_list") {
                        HymnListScreen(
                            viewModel = viewModel,
                            onHymnClick = { hymn ->
                                navController.navigate("hymn_detail/${hymn.referenceNo}")
                            }
                        )
                    }
                    composable("hymn_detail/{hymnNumber}") { backStackEntry ->
                        val hymnNumber = backStackEntry.arguments?.getString("hymnNumber")
                        val hymn = viewModel.getHymnByNumber(hymnNumber ?: "")
                        if (hymn != null) {
                            HymnDetailScreen(
                                hymn = hymn,
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
