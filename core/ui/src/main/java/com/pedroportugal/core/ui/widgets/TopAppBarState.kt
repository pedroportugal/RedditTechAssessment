package com.pedroportugal.core.ui.widgets

import androidx.compose.runtime.Composable

data class TopAppBarState(
    val title: @Composable (() -> Unit)? = null,
    val actions: @Composable (() -> Unit)? = null,
    val navigation: @Composable (() -> Unit)? = null,
)