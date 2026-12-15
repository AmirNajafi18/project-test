package com.example.solidcleancodes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import com.example.solidcleancodes.Depenc_solid.mainDependSolid
import com.example.solidcleancodes.ui.theme.SOLIDCLEANCODESTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SOLIDCLEANCODESTheme {
                mainDependSolid()



                Column() {
                    Box(){}
                    Text("hello world")
                }
            }
        }
    }
}
//setContent {
//    SOLIDCLEANCODESTheme {
//
//    }
//}
//val netInfo = netInformation()
//if (netInfo.getNetState(this)){
//
//}
//else
//ErrorNetHandler().ShowError(this)
//}
//}