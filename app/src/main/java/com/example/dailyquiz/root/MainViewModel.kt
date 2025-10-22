package com.example.dailyquiz.root

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyquiz.API.Data.QuestionData
import com.example.dailyquiz.API.Data.QuizData
import com.example.dailyquiz.model.PreferencesManager
import com.example.dailyquiz.model.dbentity.QuestionEntity
import com.example.dailyquiz.model.dbentity.QuizEntity
import com.example.dailyquiz.repository.NetworkRep
import com.example.dailyquiz.repository.QuizHistoryRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val networkRepository: NetworkRep,
    private val quizRepository: QuizHistoryRepo,
    private val preferencesManager: PreferencesManager,
) : ViewModel() {

    private val _quiz = MutableStateFlow<QuizData>(QuizData(0, listOf()))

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

    private val _answers: MutableStateFlow<List<String>> = MutableStateFlow(listOf())
    val answers = _answers.asStateFlow()

    private var _selectedAnswer = mutableStateOf("")

    private var _currentCountQuestion = mutableIntStateOf(0)
    val currentCountQuestion = _currentCountQuestion

    private var _selectedNumberAnswer = mutableIntStateOf(-1)
    val selectedNumberAnswer = _selectedNumberAnswer

    private var _correctAnswerCount = mutableIntStateOf(0)
    val correctAnswerCount = _correctAnswerCount

    private var _nextButtonState = mutableStateOf(false)
    val nextButtonState: State<Boolean> = _nextButtonState

    private var _isEndQuiz = mutableStateOf(false)
    val isEndQuiz: State<Boolean> = _isEndQuiz

    private var _loading = mutableStateOf(false)
    val loading: State<Boolean> = _loading

    private var _isSuccess = mutableStateOf(false)
    val isSuccess: State<Boolean> = _isSuccess

    private var _failedRequest = mutableStateOf(false)
    val failedRequest: State<Boolean> = _failedRequest

    private val _limit = 5
    val limit = _limit

    fun loadingQuiz() {
        if (_loading.value == true)
            return

        viewModelScope.launch {
            _loading.value = true
            val response = networkRepository.getRandomQuiz(
                count = _limit
            )
            if (response == null) {
                _failedRequest.value = true
                _loading.value = false
                return@launch
            }
            _quiz.update { response.body()!! }
            getQuestion()
            _isSuccess.value = true
        }
    }

    fun selectAnswer(index: Int, answer: String) {
        _selectedNumberAnswer.intValue = index
        _selectedAnswer.value = answer
        _nextButtonState.value = true
    }

    fun nextQuestion() {
        if (_selectedAnswer.value == currentQuestion.value.correctAnswer) {
            _correctAnswerCount.intValue++
        }

        getQuestion()
        resetQuestion()
    }

    fun getQuestion() {
        if (_currentCountQuestion.intValue == _quiz.asStateFlow().value.results.size) {
            _isEndQuiz.value = true
            return
        }

        _currentQuestion.update { _quiz.asStateFlow().value.results[_currentCountQuestion.intValue] }
        _answers.update {
            (currentQuestion.value.incorrectAnswers + currentQuestion.value.correctAnswer).shuffled()
        }
        _currentCountQuestion.intValue++
    }

    fun resetQuestion() {
        _selectedNumberAnswer.intValue = -1
        _nextButtonState.value = false
    }

    fun resetRequest() {
        _failedRequest.value = false
        _isSuccess.value = false
        _loading.value = false
    }

    fun resetState() {
        resetQuestion()
        _isEndQuiz.value = false
        _currentCountQuestion.intValue = 0
        _correctAnswerCount.intValue = 0
    }

    fun saveQuiz(){
        viewModelScope.launch {
            val idQuiz = quizRepository.insertQuiz(
                quiz = QuizEntity(
                    quizName = "Quiz ${preferencesManager.updatedQuizCount()}",
                    stars = _correctAnswerCount.intValue,
                    timeFinish = LocalDateTime.now()

                )
            )

            _quiz.asStateFlow().value.results.forEach {
                quizRepository.insertQuestion(
                    question = QuestionEntity(
                        quizId = idQuiz,
                        question = it.question,
                        answers = (it.incorrectAnswers + it.correctAnswer).joinToString()
                    )
                )
            }
        }
    }
}