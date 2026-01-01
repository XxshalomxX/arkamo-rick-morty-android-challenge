package com.example.arkamorickmortychallenge.ui.util

import android.util.Log
import retrofit2.HttpException
import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

private const val TAG = "CharactersError"

fun mapErrorMessage(t: Throwable): String {

    val technicalMessage = when (t) {
        is HttpException -> {
            "HTTP ${t.code()} - ${t.message()}"
        }
        is UnknownHostException -> {
            "UnknownHostException - host could not be resolved"
        }
        is SocketTimeoutException -> {
            "SocketTimeoutException - request timed out"
        }
        is ConnectException -> {
            "ConnectException - failed to connect to server"
        }
        is IOException -> {
            "IOException - network I/O error"
        }
        else -> {
            "Unexpected error - ${t::class.java.simpleName}"
        }
    }

    Log.e(
        TAG,
        "Error loading characters: $technicalMessage",
        t
    )

    return "Ocurrió un problema al cargar la información. Intenta nuevamente."
}
