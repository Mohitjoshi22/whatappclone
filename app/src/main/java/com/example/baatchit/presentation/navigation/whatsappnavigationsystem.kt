package com.example.baatchit.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.baatchit.presentation.callscreen.callscreen
import com.example.baatchit.presentation.communityscreen.communityscreen
import com.example.baatchit.presentation.homescreen.homescreen
import com.example.baatchit.presentation.proflie.userprofilesetscreen
import com.example.baatchit.presentation.splashscreen.splashscreen
import com.example.baatchit.presentation.updatescreen.updatescreen
import com.example.baatchit.presentation.userreagistrationscreen.userregisterationscreen
import com.example.baatchit.presentation.viewmodel.Baseviewmodel
import com.example.baatchit.presentation.welcomescreen.welcomescreen


@Composable
fun whatsappnavigationsystem() {

    val navController = rememberNavController()

    NavHost(startDestination = routes.splashscreen, navController = navController){
        composable<routes.splashscreen>{
            splashscreen(navController)
        }

        composable<routes.welcomescreen>{
            welcomescreen(navController)
        }

        composable<routes.userregistrationscreen>{
            userregisterationscreen(navController)
        }

        composable<routes.homescreen>{
            val baseviewmodel: Baseviewmodel = hiltViewModel()
            homescreen(navController,baseviewmodel)
        }

        composable<routes.updatescreen> {
            updatescreen(navController)
        }

        composable<routes.communityscreen> {
            communityscreen(navController)
        }

        composable<routes.callscreen> {
            callscreen(navController)
        }
        composable<routes.userprofilesetscreen> {
            userprofilesetscreen(navHostController = navController)

        }

    }
}