package com.example.dailyquiz.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailyquiz.model.dbentity.QuizEntity
import com.example.dailyquiz.repository.QuizHistoryRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val quizRepository: QuizHistoryRepo,
) : ViewModel() {
    private var _allQuiz: MutableStateFlow<ImmutableList<QuizEntity>> =
        MutableStateFlow(persistentListOf())
    val allQuiz = _allQuiz.asStateFlow()

    init {
        viewModelScope.launch {
            quizRepository.getAllQuiz().collectLatest { it ->
                _allQuiz.update { oldIt -> it.toImmutableList() }
            }
        }
    }
}