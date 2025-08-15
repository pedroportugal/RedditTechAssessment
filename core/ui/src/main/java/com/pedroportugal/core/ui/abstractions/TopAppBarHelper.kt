package com.pedroportugal.core.ui.abstractions

import androidx.compose.runtime.Composable
import kotlinx.coroutines.flow.Flow


interface TopAppBarHelper {

    val onTitleChanged: Flow<@Composable (() -> Unit)?>

    val onNavigationChanged: Flow<@Composable (() -> Unit)?>

    val onActionsChanged: Flow<@Composable (() -> Unit)?>

    fun setup(
        title: (@Composable () -> Unit)? = null,
        navigation: (@Composable () -> Unit)? = null,
        actions: (@Composable () -> Unit)? = null,
    )
}