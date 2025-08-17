package com.example.auth

import com.example.auth.model.User
import com.example.auth.model.Result

class AuthRepository {
    suspend fun login(email: String, password: String): Result<User> {
        return if (email == "test@example.com" && password == "123456") {
            Result.Success(User(email, password))
        } else {
            Result.Error(Exception("Неверный email или пароль"))
        }
    }

    suspend fun register(email: String, password: String, name: String): Result<User> {
        return if (email.isNotEmpty() && password.isNotEmpty() && name.isNotEmpty()) {
            Result.Success(User(email, password, name))
        } else {
            Result.Error(Exception("Заполните все поля"))
        }
    }
}