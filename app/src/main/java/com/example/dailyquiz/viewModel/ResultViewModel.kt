package com.example.dailyquiz.viewModel

import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.dailyquiz.enums.EResultDescription
import com.example.dailyquiz.enums.EResultLabel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class ResultViewModel @Inject constructor(
) : ViewModel() {

    private var _keyLabel = EResultLabel.ZERO
    private var _keyDescription = EResultDescription.ZERO

    private val _label = mutableStateOf("")
    val label = _label

    private val _description = mutableStateOf("")
    val description = _description

    private val _currentStars =  mutableIntStateOf(0)
    val currentStars =  _currentStars

    fun setStars(value: Int){
        _currentStars.intValue = value
        setResulStrings()
    }

    fun setResulStrings(){
        _keyLabel = EResultLabel.entries.toTypedArray()[_currentStars.intValue]
        _keyDescription = EResultDescription.entries.toTypedArray()[_currentStars.intValue]

        _label.value = _keyLabel.value
        _description.value = _keyDescription.value
    }
}