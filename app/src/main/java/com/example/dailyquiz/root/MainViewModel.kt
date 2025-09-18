package com.example.dailyquiz.root

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyquiz.API.Data.QuestionData
import com.example.dailyquiz.API.Data.QuizData
import com.example.dailyquiz.API.QuizController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    private val _quizController by lazy { QuizController() }

    private val _quiz = MutableStateFlow<QuizData>(QuizData(0, listOf()))
    val quiz: StateFlow<QuizData> = _quiz.asStateFlow()

    private val _currentQuestion = MutableStateFlow<QuestionData>(
        QuestionData(
            type = "",
            difficulty = "",
            category = "",
            question = "",
            correctAnswer = "",
            incorrectAnswers = emptyList()
        )
    )
    val currentQuestion: StateFlow<QuestionData> = _currentQuestion.asStateFlow()
    //val answers: List<String> = _currentQuestion.asStateFlow().value.incorrectAnswers + _currentQuestion.asStateFlow().value.correctAnswer


    private var _loading = mutableStateOf(false)
    val loading: State<Boolean> = _loading

    private var _isSuccess = mutableStateOf(false)
    val isSuccess: State<Boolean> = _isSuccess

    private var _failedRequest = mutableStateOf(false)
    val failedRequest: State<Boolean> = _failedRequest

    private var _failedResponse = mutableStateOf(false)
    val failedResponse: State<Boolean> = _failedResponse

    private val _limit = 5
    val limit = _limit

    private var _currentCountQuestion = 0
    val currentCountQuestion = _currentCountQuestion + 1

    init {
        //loadingQuiz()
    }

    fun loadingQuiz() {
        if (_loading.value == true)
            return
        viewModelScope.launch {
            _loading.value = true
            _isSuccess.value = false
            try {
                val response = _quizController.requestRandomQuiz(
                    count = _limit
                )
                if (response == null) {
                    _failedResponse.value = true
                    _loading.value = false
                    return@launch
                }
                _quiz.update { response.body()!! }
                updateQuestion()
                _isSuccess.value = true
            } catch (e: Exception) {
                println(e)
                _failedRequest.value = true
            } finally {
                _loading.value = false
            }
        }
    }

    fun updateQuestion() {
        _currentQuestion.update { _quiz.asStateFlow().value.results[_currentCountQuestion] }
        _currentCountQuestion++
    }

    fun resetFailedRequest() {
        _failedRequest.value = false
    }
}