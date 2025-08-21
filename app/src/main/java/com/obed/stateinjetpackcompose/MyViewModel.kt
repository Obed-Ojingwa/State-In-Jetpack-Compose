package com.obed.stateinjetpackcompose

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ViewModelMy : ViewModel(){

    var count by mutableStateOf(0)

    fun adder(){
        count++
    }
}