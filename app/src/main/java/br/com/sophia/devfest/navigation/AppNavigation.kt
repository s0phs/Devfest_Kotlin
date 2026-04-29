package br.com.sophia.devfest.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import br.com.sophia.devfest.model.Talk
import br.com.sophia.devfest.navigation.navtype.TalkNavType
import br.com.sophia.devfest.ui.screens.about.AboutScreen
import br.com.sophia.devfest.ui.screens.home.HomeScreen
import br.com.sophia.devfest.ui.screens.login.LoginScreen
import br.com.sophia.devfest.ui.screens.signin.SignInScreen
import br.com.sophia.devfest.ui.screens.splash.SplashScreen
import br.com.sophia.devfest.ui.screens.talk.TalkDetailScreen
import kotlin.reflect.typeOf

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute
    ) {
        composable<SplashRoute> {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(LoginRoute) {
                        popUpTo<SplashRoute> {//tira as telas anteriores da pilha até a Splash
                            inclusive = true //com isso remove inclusive a splash
                            //quando clicar no "voltar" na tela de login vai fechar o app
                        }
                    }

                }
            )
        }

        composable<LoginRoute> {
            LoginScreen(
                onLoginClick = { email ->
                    navController.navigate(HomeRoute(email = email)){
                        popUpTo<LoginRoute>{
                            inclusive = true
                        }
                    }
                },

                /* OUTRA OPÇÃO
                onLoginClick = {
                    navController.navigate(SighInRoute(email = it))
                },
                */
                onSignInClick = { email ->
                    navController.navigate(SighInRoute(email = email))
                }
            )
        }

        composable<AboutRoute> {
            AboutScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<SighInRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<SighInRoute>()
            SignInScreen(
                email = args.email,
                onCreateAccountClick = { email ->
                    navController.navigate(HomeRoute(email = email)){
                        //depois de clicar em criar conta e entrar na home, na hora de voltar é para fechar o app
                        popUpTo<LoginRoute>{//aqui é o LoginRoute, pq ela seria a primeira tela que foi aberta na navegação
                            inclusive = true
                        }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<HomeRoute> { backStackEntry ->
            val args = backStackEntry.toRoute<HomeRoute>()
            HomeScreen(
                email = args.email,
                onAboutClick = {
                    navController.navigate(AboutRoute)
                },
                onLogoutClick = {
                    navController.navigate(LoginRoute){
                        popUpTo<HomeRoute>{
                            inclusive = true
                        }
                    }
                },
                onTalkClick = { talk ->
                    navController.navigate(TalkDetailRoute(talk = talk))
                }
            )
        }

        composable<TalkDetailRoute> (
            typeMap = mapOf(
                typeOf<Talk>() to TalkNavType
            )
        ){ backStackEntry ->
            val args = backStackEntry.toRoute<TalkDetailRoute>()
            TalkDetailScreen(args.talk) {
                navController.popBackStack()
            }

        }

    }

}