package com.example.solidcleancodes

import android.content.Context
import android.util.Log
import android.widget.Toast

open class ErrorNetHandler {
    open fun ShowError(context : Context){
        Log.i("NET_ERROR","you are curectly offline")
        Log.i("NET_ERROR","192.168.1.1")
        Toast.makeText(context, "no internet", Toast.LENGTH_SHORT).show()
    }
}