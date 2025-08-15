package com.pedroportugal.core.network.entities

import android.content.Context
import com.pedroportugal.core.resources.R

sealed class ErrorReason: Throwable() {

    data object NetworkConnection : ErrorReason()

    data object LoadFailed : ErrorReason()
}

fun ErrorReason.parseMessage(context: Context): String {
    return when (val error = this) {
        ErrorReason.LoadFailed -> context.getString(R.string.msg_failed_load)
        ErrorReason.NetworkConnection -> context.getString(R.string.msg_no_network)
    }
}
