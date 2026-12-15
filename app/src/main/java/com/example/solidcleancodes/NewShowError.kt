package com.example.solidcleancodes

import android.content.Context
import android.util.Log

class NewShowError : ErrorNetHandler() {
    override fun ShowError(context: Context) {
        Log.i("NET_ERROR","you are curectly offline")
        Log.i("NET_ERROR","192.168.1.1")
    }
}