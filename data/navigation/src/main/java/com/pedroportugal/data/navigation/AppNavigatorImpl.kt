package com.pedroportugal.data.navigation

import android.content.Intent
import androidx.lifecycle.MutableLiveData
import com.pedroportugal.core.navigation.entities.NavTarget
import com.pedroportugal.core.navigation.abstractions.AppNavigator
import com.pedroportugal.core.navigation.abstractions.NavEventProvider
import com.pedroportugal.core.navigation.entities.NavEvent
import com.ramcosta.composedestinations.navigation.DestinationsNavOptionsBuilder
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class AppNavigatorImpl @Inject constructor() : AppNavigator, NavEventProvider {

    // Needs to be a live data in order to ensure it'll be listening
    // everytime a deeplink is triggered when app is closed
    private val navigationEventLiveData = MutableLiveData<NavEvent>()
    override val navigationEvent = navigationEventLiveData

    override fun navigateTo(
        navTarget: NavTarget,
        navOptionsBuilder: DestinationsNavOptionsBuilder.() -> Unit
    ) {
        navigationEventLiveData.value = NavEvent.NavigateToTarget(target = navTarget)
    }

    override fun navigateToUrl(url: String) {
        navigationEventLiveData.value = NavEvent.NavigateToUrl(url = url)
    }

    override fun navigateToCoords(lat: Double, long: Double) {
        navigationEventLiveData.value = NavEvent.NavigateToCoords(lat = lat, long = long)
    }

    override fun navigateBack() {
        navigationEventLiveData.value = NavEvent.NavigateBack
    }

    override fun handleDeepLink(deepLinkIntent: Intent) {
        navigationEventLiveData.value = NavEvent.HandleDeepLink(deepLinkIntent = deepLinkIntent)
    }
}
