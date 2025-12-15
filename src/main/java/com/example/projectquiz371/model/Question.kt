package com.example.projectquiz371.model
enum class QuestionType {
    SINGLE_CHOICE,
    MULTI_ANSWER
}

data class Question(
    val id: Int,
    val prompt: String,
    val type: QuestionType,
    val options: List<String>,
    val correctSingleIndex: Int? = null,
    val correctMultiIndices: Set<Int> = emptySet()
)
