package com.example.auth.model

data class User(
    val email: String,
    val password: String,
    val name: String? = null
)