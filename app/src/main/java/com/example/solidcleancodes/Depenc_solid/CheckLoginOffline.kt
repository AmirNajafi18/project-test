package com.example.solidcleancodes.Depenc_solid

import androidx.compose.ui.input.pointer.PointerEventPass

class CheckLoginOffline:LoginHandlerInterface {
    private val userName = "amir"
    private val password = "123456"


    override fun chekLogin(user : String , pass: String): Boolean{
        return user == userName && pass == password
    }
}