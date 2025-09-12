package com.example.dailyquiz.viewModel

import kotlinx.coroutines.flow.MutableStateFlow

class QuizViewModel {
    private val _answers: MutableStateFlow<List<String>> = MutableStateFlow(listOf())
}