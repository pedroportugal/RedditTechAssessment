package com.pedroportugal.reddit.navigation

import androidx.navigation.NavController
import com.pedroportugal.core.navigation.entities.NavTarget
import com.pedroportugal.core.navigation.entities.NavEvent
import com.pedroportugal.presentation.characters.destinations.CharacterDetailsScreenDestination
import com.pedroportugal.presentation.characters.destinations.CharactersScreenDestination
import com.ramcosta.composedestinations.utils.toDestinationsNavigator

fun NavController.navigate(navEvent: NavEvent) {
    when (navEvent) {
        NavEvent.NavigateBack -> navigateUp()

        is NavEvent.NavigateToTarget -> {
            navigateToTarget(target = navEvent.target)
        }

        is NavEvent.HandleDeepLink -> {
            handleDeepLink(navEvent.deepLinkIntent)
        }

        else -> {}
    }
}

private fun NavController.navigateToTarget(
    target: NavTarget,
) {
    when (target) {
        is NavTarget.Home -> {
            this.toDestinationsNavigator().navigate(CharactersScreenDestination)
        }

        is NavTarget.CharacterDetails -> {
            this.toDestinationsNavigator().navigate(CharacterDetailsScreenDestination(target.item))
        }

        else -> {}
    }
}