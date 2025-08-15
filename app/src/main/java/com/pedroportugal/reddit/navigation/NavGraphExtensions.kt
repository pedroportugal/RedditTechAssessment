package com.pedroportugal.reddit.navigation

import androidx.navigation.NavDestination
import com.ramcosta.composedestinations.spec.NavGraphSpec
import com.ramcosta.composedestinations.utils.allDestinations

fun NavGraphSpec.contains(destination: NavDestination?): Boolean {
    return destination != null && allDestinations.any { it.route == destination.route }
}
