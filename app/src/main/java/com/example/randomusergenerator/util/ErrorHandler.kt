package com.example.randomusergenerator.util

import com.example.randomusergenerator.R
import retrofit2.HttpException
import java.io.IOException

object ErrorHandler {
    fun toMessageResId(t: Throwable): Int = when (t) {
        is IOException -> R.string.error_network
        is HttpException -> when (t.code()) {
            in 500..599 -> R.string.error_server
            404 -> R.string.error_not_found
            else -> R.string.api_error
        }
        else -> R.string.api_error
    }
}