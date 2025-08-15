package com.pedroportugal.presentation.characters.screens.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.pedroportugal.core.navigation.abstractions.AppNavigator
import com.pedroportugal.core.navigation.entities.NavTarget
import com.pedroportugal.core.ui.abstractions.TopAppBarHelper
import com.pedroportugal.domain.character.usecases.GetCharactersUseCase
import com.pedroportugal.domain.character.entities.Character
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersScreenViewModel @Inject constructor(
    private val appNavigator: AppNavigator,
    private val topAppBarHelper: TopAppBarHelper,
    private val getCharactersUseCase: GetCharactersUseCase,
) : ViewModel() {

    val state = MutableStateFlow<PagingData<Character>>(PagingData.empty())

    init {
        viewModelScope.launch {
            getCharacters()
        }
    }

    fun onItemClicked(item: Character) {
        appNavigator.navigateTo(NavTarget.CharacterDetails(item))
    }

    fun setupTopAppBar() {
        topAppBarHelper.setup()
    }

    private suspend fun getCharacters() {
        getCharactersUseCase.invoke()
            .distinctUntilChanged()
            .cachedIn(viewModelScope)
            .collect {
                state.value = it
            }
    }
}