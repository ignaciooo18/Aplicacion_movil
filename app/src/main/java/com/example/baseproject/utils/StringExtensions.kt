package com.example.baseproject.utils


fun String.toTitleCase(): String {
    return this.split(" ").joinToString(" ") { word ->
        word.replaceFirstChar { it.uppercase() }
    }
}

fun String.removeSpaces(): String {
    return this.replace(" ", "")
}

fun String.isOnlyLetters(): Boolean {
    return this.all { it.isLetter() }
}

fun String.isOnlyDigits(): Boolean {
    return this.all { it.isDigit() }
}

fun String.isValidEmail(): Boolean {
    val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
    return this.matches(emailRegex)
}

fun String.isValidChileanPhone(): Boolean {
    // Formato: +56912345678 o 912345678
    val phoneRegex = "^(\\+56)?[9][0-9]{8}$".toRegex()
    return this.matches(phoneRegex)
}

fun String.truncate(maxLength: Int): String {
    return if (this.length <= maxLength) this
    else "${this.take(maxLength)}..."
}

fun String.wordCount(): Int {
    return this.trim().split("\\s+".toRegex()).count { it.isNotEmpty() }
}

fun String.reverseString(): String {
    return this.reversed()
}

fun String.isPalindrome(): Boolean {
    val cleaned = this.replace("\\s".toRegex(), "").lowercase()
    return cleaned == cleaned.reversed()
}

fun String.toSnakeCase(): String {
    return this.replace(" ", "_").lowercase()
}

fun String.toKebabCase(): String {
    return this.replace(" ", "-").lowercase()
}

fun String.removeAccents(): String {
    val accents = mapOf(
        'á' to 'a', 'é' to 'e', 'í' to 'i', 'ó' to 'o', 'ú' to 'u',
        'Á' to 'A', 'É' to 'E', 'Í' to 'I', 'Ó' to 'O', 'Ú' to 'U',
        'ñ' to 'n', 'Ñ' to 'N'
    )
    return this.map { accents[it] ?: it }.joinToString("")
}

fun String.containsProfanity(profanityList: List<String> = emptyList()): Boolean {
    val lower = this.lowercase()
    return profanityList.any { lower.contains(it.lowercase()) }
}

fun String.extractNumbers(): String {
    return this.filter { it.isDigit() }
}

fun String.extractLetters(): String {
    return this.filter { it.isLetter() }
}

fun String.countVowels(): Int {
    val vowels = "aeiouáéíóúAEIOUÁÉÍÓÚ"
    return this.count { it in vowels }
}

fun String.countConsonants(): Int {
    val vowels = "aeiouáéíóúAEIOUÁÉÍÓÚ"
    return this.count { it.isLetter() && it !in vowels }
}

fun String.hasMinLength(min: Int): Boolean {
    return this.length >= min
}

fun String.hasMaxLength(max: Int): Boolean {
    return this.length <= max
}

fun String.hasLengthInRange(min: Int, max: Int): Boolean {
    return this.length in min..max
}

fun String.toIntSafe(): Int? {
    return this.toIntOrNull()
}

fun String.toDoubleSafe(): Double? {
    return this.toDoubleOrNull()
}

fun String.repeatString(times: Int): String {
    return this.repeat(times)
}

fun String.startsWithVowel(): Boolean {
    if (this.isEmpty()) return false
    val firstChar = this.first().lowercaseChar()
    return firstChar in "aeiouáéíóú"
}

fun String.endsWithVowel(): Boolean {
    if (this.isEmpty()) return false
    val lastChar = this.last().lowercaseChar()
    return lastChar in "aeiouáéíóú"
}

fun String.center(width: Int): String {
    if (this.length >= width) return this
    val leftPadding = (width - this.length) / 2
    val rightPadding = width - this.length - leftPadding
    return " ".repeat(leftPadding) + this + " ".repeat(rightPadding)
}