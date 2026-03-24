package br.edu.satc.navigationcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import br.edu.satc.navigationcompose.data.clues
import br.edu.satc.navigationcompose.screens.ClueScreen
import br.edu.satc.navigationcompose.screens.HomeScreen
import br.edu.satc.navigationcompose.screens.TreasureScreen
import br.edu.satc.navigationcompose.ui.theme.NavigationComposeTheme
import br.edu.satc.navigationcompose.viewmodel.GameViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NavigationComposeTheme {
                val navController = rememberNavController()
                val gameViewModel: GameViewModel = viewModel()

                // Duração padrão das animações de transição
                val transitionDuration = 350

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    // Animação de entrada: nova tela desliza da direita
                    enterTransition = {
                        slideInHorizontally(
                            initialOffsetX = { it },
                            animationSpec = tween(transitionDuration)
                        ) + fadeIn(tween(transitionDuration))
                    },
                    // Animação de saída: tela atual sai pela esquerda
                    exitTransition = {
                        slideOutHorizontally(
                            targetOffsetX = { -it },
                            animationSpec = tween(transitionDuration)
                        ) + fadeOut(tween(transitionDuration))
                    },
                    // Animação ao voltar (pop): tela anterior volta da esquerda
                    popEnterTransition = {
                        slideInHorizontally(
                            initialOffsetX = { -it },
                            animationSpec = tween(transitionDuration)
                        ) + fadeIn(tween(transitionDuration))
                    },
                    // Animação de saída ao voltar: tela atual sai pela direita
                    popExitTransition = {
                        slideOutHorizontally(
                            targetOffsetX = { it },
                            animationSpec = tween(transitionDuration)
                        ) + fadeOut(tween(transitionDuration))
                    }
                ) {

                    // Ação compartilhada: voltar para Home limpando a pilha
                    val goHome: () -> Unit = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    }

                    composable("home") {
                        HomeScreen(
                            onStartGame = {
                                gameViewModel.startGame()
                                navController.navigate("clue/0")
                            }
                        )
                    }

                    composable(
                        route = "clue/{index}",
                        arguments = listOf(navArgument("index") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val index = backStackEntry.arguments?.getInt("index") ?: 0
                        ClueScreen(
                            clueIndex = index,
                            onNext = { nextIndex ->
                                if (nextIndex >= clues.size) {
                                    navController.navigate("treasure") {
                                        popUpTo("home")
                                    }
                                } else {
                                    navController.navigate("clue/$nextIndex")
                                }
                            },
                            onBack = { navController.popBackStack() },
                            onGoHome = goHome
                        )
                    }

                    composable("treasure") {
                        TreasureScreen(
                            gameViewModel = gameViewModel,
                            onRestart = goHome,
                            onGoHome = goHome
                        )
                    }
                }
            }
        }
    }
}
