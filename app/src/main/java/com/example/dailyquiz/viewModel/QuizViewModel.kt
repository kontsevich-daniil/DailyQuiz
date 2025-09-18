package com.example.dailyquiz.viewModel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor() : ViewModel() {
    private val _answers: MutableStateFlow<List<String>> = MutableStateFlow(listOf())
    private val _login: MutableStateFlow<String> = MutableStateFlow("")


}