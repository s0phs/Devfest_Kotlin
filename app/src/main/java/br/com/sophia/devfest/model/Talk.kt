package br.com.sophia.devfest.model

import kotlinx.serialization.Serializable

@Serializable
data class Talk(
    val id: Int,
    val title: String,
    val speaker: String,
    val time: String,
    val description: String,
    val category: TalkCategory
)