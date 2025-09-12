package com.example.dailyquiz.root

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyquiz.API.Data.QuizData
import com.example.dailyquiz.API.QuizController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel: ViewModel() {

    private val _quizController by lazy { QuizController() }

    private var _quiz = MutableStateFlow<List<QuizData>>(emptyList())
    var gifsList: StateFlow<List<QuizData>> = _quiz.asStateFlow()

    private var _loading = mutableStateOf(false)
    //val loading: State<Boolean> = _loading

    private var _failedRequest = mutableStateOf(false)
    //val failedRequest: State<Boolean> = _failedRequest

    private var _failedResponse = mutableStateOf(false)
    //val failedResponse: State<Boolean> = _failedResponse

    private val limit = 5

    init {
        loadingGifs()
    }

    fun loadingGifs() {
        viewModelScope.launch {
            _loading.value = true
            try {
                val response = _quizController.requestRandomQuiz(
                    count = limit
                )

                _failedResponse.value = response == null
            } catch (e: Exception) {
                _failedRequest.value = true
                _failedResponse.value = true
            } finally {
                _loading.value = false
            }
        }
    }

    fun resetFailedRequest(){
        _failedRequest.value = false
    }
}