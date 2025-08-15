package com.pedroportugal.reddit.ui.screens

import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.pedroportugal.reddit.navigation.navigate
import com.pedroportugal.core.navigation.abstractions.NavEventProvider
import com.pedroportugal.core.navigation.entities.NavEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    navEventProvider: NavEventProvider,
) : ViewModel() {

    fun buildMapsUrl(navEvent: NavEvent.NavigateToCoords): String {
        return "https://www.google.com/maps/search/?api=1&query=${navEvent.lat},${navEvent.long}"
    }

    val navEvent = navEventProvider.navigationEvent
}