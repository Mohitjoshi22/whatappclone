package com.example.baatchit.presentation.navigation

import kotlinx.serialization.Serializable

sealed class routes {

    @Serializable
    data object splashscreen : routes()

    @Serializable
    data object welcomescreen : routes()

    @Serializable
    data object userregistrationscreen : routes()

    @Serializable
    data object homescreen : routes()

    @Serializable
    data object updatescreen : routes()

    @Serializable
    data object communityscreen : routes()

    @Serializable
    data object callscreen : routes()

    @Serializable
    data object userprofilesetscreen : routes()

    @Serializable
    data object settingscreen : routes()

    @Serializable
    data object Chatscreen : routes() {

        const val route="chat_screen/{phonenumber}"
        fun createRoutes(phonenumber: String) = "chat_screen/$phonenumber"
    }

}