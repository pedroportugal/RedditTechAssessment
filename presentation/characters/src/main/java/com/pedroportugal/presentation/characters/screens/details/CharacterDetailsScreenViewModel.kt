package com.pedroportugal.presentation.characters.screens.details

import androidx.compose.runtime.Composable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.pedroportugal.core.navigation.abstractions.AppNavigator
import com.pedroportugal.core.ui.abstractions.TopAppBarHelper
import com.pedroportugal.domain.character.entities.Character
import com.pedroportugal.presentation.characters.destinations.CharacterDetailsScreenDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CharacterDetailsScreenViewModel @Inject constructor(
    private val appNavigator: AppNavigator,
    private val topAppBarHelper: TopAppBarHelper,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val args = CharacterDetailsScreenDestination.argsFrom(savedStateHandle)

    val item: Character
        get() = args.item

    fun navigateBack() {
        appNavigator.navigateBack()
    }

    fun setupTopAppBar(
        title: (@Composable () -> Unit),
        navigation: (@Composable () -> Unit)
    ) {
        topAppBarHelper.setup(
            title = title,
            navigation = navigation
        )
    }
}