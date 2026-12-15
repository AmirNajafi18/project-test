package com.example.solidcleancodes.Depenc_solid

class CheckLoginOnline:LoginHandlerInterface {
    private val userName = "Server User Name"
    private val password = "Server Password"


    override fun chekLogin(user : String , pass: String): Boolean{
        return user == userName && pass == password
    }
}