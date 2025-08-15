package com.pedroportugal.core.ui.widgets

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pedroportugal.core.ui.abstractions.TopAppBarHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class TopAppBarViewModel @Inject constructor(
    topAppBarHelper: TopAppBarHelper,
) : ViewModel() {

    private val title = MutableStateFlow<(@Composable () -> Unit)?>(null)
    private val actions = MutableStateFlow<(@Composable () -> Unit)?>(null)
    private val navigation = MutableStateFlow<(@Composable () -> Unit)?>(null)

    init {

        topAppBarHelper.onTitleChanged.onEach {
            title.value = it
        }.launchIn(viewModelScope)

        topAppBarHelper.onNavigationChanged.onEach {
            navigation.value = it
        }.launchIn(viewModelScope)

        topAppBarHelper.onActionsChanged.onEach {
            actions.value = it
        }.launchIn(viewModelScope)
    }

    val state = combine(
        title,
        actions,
        navigation,
    ) { title, actions, navigation ->
        TopAppBarState(
            title = title,
            navigation = navigation,
            actions = actions,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = TopAppBarState()
    )
}