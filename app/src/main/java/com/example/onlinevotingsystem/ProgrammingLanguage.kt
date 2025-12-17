package com.example.onlinevotingsystem

// This is the data structure for the items you will vote on.
data class ProgrammingLanguage(
    val id: String = "",
    val name: String = "",
    val voteCount: Long = 0 // <-- Ensure this field name is used
)