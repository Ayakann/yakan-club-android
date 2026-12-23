package com.example.yakannnn.utils

object ValidationUtils {

    fun isUsernameValid(username: String): Boolean {
        return username.length >= 4 && username.any { it.isDigit() } && username.any { it.isLetter() }
    }

    fun isEmailValid(email: String): Boolean {
        return email.endsWith("@gmail.com")
    }

    fun isPasswordValid(password: String): Boolean {
        val passwordPattern = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$"
        val pattern = Regex(passwordPattern)
        return pattern.matches(password)
    }
}
