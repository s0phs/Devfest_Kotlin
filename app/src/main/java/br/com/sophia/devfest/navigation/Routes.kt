package br.com.sophia.devfest.navigation

import br.com.sophia.devfest.model.Talk
import kotlinx.serialization.Serializable

@Serializable
object SplashRoute

@Serializable
object LoginRoute

@Serializable
object AboutRoute

@Serializable
//quando for passar parametro
data class SighInRoute(
    val email: String
)

@Serializable
data class HomeRoute(
    val email: String
)

@Serializable
data class TalkDetailRoute(
    val talk: Talk
)