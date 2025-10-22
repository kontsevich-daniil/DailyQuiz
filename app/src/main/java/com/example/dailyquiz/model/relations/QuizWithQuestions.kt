package com.example.dailyquiz.model.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.example.dailyquiz.model.dbentity.QuestionEntity
import com.example.dailyquiz.model.dbentity.QuizEntity

data class QuizWithQuestions (
    @Embedded val quiz: QuizEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "quiz_id"
    )
    val questions: List<QuestionEntity>
)