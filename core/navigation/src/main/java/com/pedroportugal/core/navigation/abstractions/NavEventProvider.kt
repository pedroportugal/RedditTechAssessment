package com.pedroportugal.core.navigation.abstractions

import androidx.lifecycle.LiveData
import com.pedroportugal.core.navigation.entities.NavEvent

interface NavEventProvider {

    val navigationEvent: LiveData<NavEvent>
}
