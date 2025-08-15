package com.pedroportugal.core.navigation.abstractions

import android.content.Intent
import com.pedroportugal.core.navigation.entities.NavTarget
import com.ramcosta.composedestinations.navigation.DestinationsNavOptionsBuilder

interface AppNavigator {

    /**
     * Should be used to navigate between Destinations of different modules. Since the actual
     * Destination/Direction of a target module is unknown to the caller module, the target area can
     * be specified here and is resolved later where all the ui modules come together.
     */
    fun navigateTo(
        navTarget: NavTarget,
        navOptionsBuilder: DestinationsNavOptionsBuilder.() -> Unit = {}
    )

    fun navigateToUrl(url: String)

    fun navigateToCoords(lat: Double, long: Double)

    /**
     * Should be used to navigate back one time in the backstack.
     */
    fun navigateBack()

    fun handleDeepLink(deepLinkIntent: Intent)
}
