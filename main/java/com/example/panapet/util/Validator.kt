package com.example.panapet.util

object Validator {
    fun isValidPhone(phone: String): Boolean =
        phone.matches(Regex("^\\+?[0-9]{10,15}$"))

    fun isValidEmail(email: String): Boolean =
        email.matches(Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))

    fun isValidAge(age: String): Boolean =
        age.toIntOrNull()?.let { it in 0..40 } ?: false

    fun isNotBlank(value: String): Boolean = value.isNotBlank()
}