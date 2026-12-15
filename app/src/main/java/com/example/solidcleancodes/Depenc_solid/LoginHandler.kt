package com.example.solidcleancodes.Depenc_solid

import android.util.Log

class LoginHandler(
    private val checkLoginHandlerInterface: LoginHandlerInterface
) {
    fun login(user : String , pass : String){
        val login = checkLoginHandlerInterface.chekLogin(user , pass)

        if (login)
            Log.i("OK","ok")
        else
            Log.i("ERROR","error")
    }
}