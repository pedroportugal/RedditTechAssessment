package com.pedroportugal.core.navigation.entities

import android.content.Intent

sealed interface NavEvent {

    data object NavigateBack : NavEvent

    data class NavigateToTarget(
        val target: NavTarget
    ) : NavEvent

    data class NavigateToUrl(
        val url: String
    ) : NavEvent

    data class NavigateToCoords(
        val lat: Double,
        val long: Double
    ) : NavEvent

    data class HandleDeepLink(
        val deepLinkIntent: Intent
    ) : NavEvent
}
