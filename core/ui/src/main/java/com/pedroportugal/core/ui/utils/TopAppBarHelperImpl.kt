package com.pedroportugal.core.ui.utils

import androidx.compose.runtime.Composable
import com.pedroportugal.core.ui.abstractions.TopAppBarHelper
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class TopAppBarHelperImpl @Inject constructor() : TopAppBarHelper {

    private val _onTitleChanged = MutableSharedFlow<@Composable (() -> Unit)?>(
        replay = 0,
        extraBufferCapacity = Int.MAX_VALUE
    )

    private val _onNavigationChanged = MutableSharedFlow<@Composable (() -> Unit)?>(
        replay = 0,
        extraBufferCapacity = Int.MAX_VALUE
    )

    private val _onActionsChanged = MutableSharedFlow<@Composable (() -> Unit)?>(
        replay = 0,
        extraBufferCapacity = Int.MAX_VALUE
    )

    override val onTitleChanged: Flow<@Composable (() -> Unit)?> = _onTitleChanged

    override val onNavigationChanged: Flow<@Composable (() -> Unit)?> = _onNavigationChanged

    override val onActionsChanged: Flow<@Composable (() -> Unit)?> = _onActionsChanged

    override fun setup(
        title: (@Composable () -> Unit)?,
        navigation: (@Composable () -> Unit)?,
        actions: (@Composable () -> Unit)?,
    ) {
        changeTitle(title)
        changeNavigation(navigation)
        changeActions(actions)
    }

    private fun changeTitle(title: @Composable (() -> Unit)?) {
        _onTitleChanged.tryEmit(title)
    }

    private fun changeNavigation(navigation: @Composable (() -> Unit)?) {
        _onNavigationChanged.tryEmit(navigation)
    }

    private fun changeActions(actions: @Composable (() -> Unit)?) {
        _onActionsChanged.tryEmit(actions)
    }
}