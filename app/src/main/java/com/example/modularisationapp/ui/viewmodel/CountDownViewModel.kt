package com.example.modularisationapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

class CountDownViewModel: ViewModel() {



     val countDown = flow<Int> {
         val startTime = 10
         var currentValue = startTime
         emit(startTime)

         while (currentValue > 0) {
             delay(1000L)
             currentValue--;
             emit(currentValue)
         }
     }

    init {
        collectFlow()
    }
    // so here whenever currentValue will change then we are emitting the value to the collectFlow()
    private fun collectFlow() {
        viewModelScope.launch {
            countDown.collect {
                println("The current time is $it")
            }
        }
    }
}