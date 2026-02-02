package com.example.leboncointestapp.domain.utils

fun String?.formatAndConvertToDouble() =
    this?.
    replace(",", ".")?.
    toDoubleOrNull() ?: 0.0