package com.example.lifecyclev5.data


data class Profile(
    val age: Int = 0,
    val hasDrivingLicense: Boolean = false,
    val gender: String = "",
    val email: String = "",
    val education: String = ""
) {
    fun isEmpty(): Boolean = age == 0 && !hasDrivingLicense && gender.isBlank() && email.isBlank() && education.isBlank()
}