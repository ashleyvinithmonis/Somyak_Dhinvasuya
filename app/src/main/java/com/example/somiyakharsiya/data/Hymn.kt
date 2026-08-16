package com.example.somiyakharsiya.data

import kotlinx.serialization.Serializable

@Serializable
data class Hymn(
    val referenceNo: String,
    val name: String,
    val type: String,
    val lyrics: String = "",
    val sino: String = ""
) {
    // Computed properties for compatibility with existing UI
    val number: String get() = referenceNo.replace("-", ".")
    val title: String get() = name
    val alphabet: String get() = referenceNo.takeWhile { it != '-' }
}
