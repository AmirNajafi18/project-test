package com.example.solidcleancodes

import android.content.Context
class netInformation {
    fun getNetState (context : Context): Boolean{
        ErrorNetHandler().ShowError(context)
        return context.isRestricted
    }
}