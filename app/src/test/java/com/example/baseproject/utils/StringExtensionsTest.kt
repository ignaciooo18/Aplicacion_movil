package com.example.baseproject.utils

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class StringExtensionsTest : StringSpec({

    "toTitleCase debe capitalizar primera letra de cada palabra" {
        "hola mundo".toTitleCase() shouldBe "Hola Mundo"
    }

    "toTitleCase debe manejar una palabra" {
        "hola".toTitleCase() shouldBe "Hola"
    }

    "toTitleCase debe manejar string vacío" {
        "".toTitleCase() shouldBe ""
    }

    "toTitleCase debe manejar múltiples espacios" {
        "hola  mundo".toTitleCase() shouldBe "Hola  Mundo"
    }

    "removeSpaces debe eliminar todos los espacios" {
        "hola mundo".removeSpaces() shouldBe "holamundo"
    }

    "removeSpaces debe manejar string sin espacios" {
        "hola".removeSpaces() shouldBe "hola"
    }

    "removeSpaces debe manejar string vacío" {
        "".removeSpaces() shouldBe ""
    }

    "removeSpaces debe eliminar múltiples espacios consecutivos" {
        "hola   mundo".removeSpaces() shouldBe "holamundo"
    }

    "isOnlyLetters debe retornar true para letras" {
        "abc".isOnlyLetters() shouldBe true
    }

    "isOnlyLetters debe retornar false para números" {
        "abc123".isOnlyLetters() shouldBe false
    }

    "isOnlyLetters debe retornar false para espacios" {
        "ab c".isOnlyLetters() shouldBe false
    }

    "isOnlyLetters debe retornar true para string vacío" {
        "".isOnlyLetters() shouldBe true
    }

    "isOnlyDigits debe retornar true para números" {
        "123".isOnlyDigits() shouldBe true
    }

    "isOnlyDigits debe retornar false para letras" {
        "123abc".isOnlyDigits() shouldBe false
    }

    "isOnlyDigits debe retornar false para espacios" {
        "12 3".isOnlyDigits() shouldBe false
    }

    "isOnlyDigits debe retornar true para string vacío" {
        "".isOnlyDigits() shouldBe true
    }

    "isValidEmail debe validar email correcto" {
        "test@example.com".isValidEmail() shouldBe true
    }

    "isValidEmail debe rechazar email sin @" {
        "testexample.com".isValidEmail() shouldBe false
    }

    "isValidEmail debe rechazar email sin dominio" {
        "test@".isValidEmail() shouldBe false
    }

    "isValidEmail debe rechazar email sin extensión" {
        "test@example".isValidEmail() shouldBe false
    }

    "isValidEmail debe validar email con guiones" {
        "test-user@example.com".isValidEmail() shouldBe true
    }

    "isValidChileanPhone debe validar número con código país" {
        "+56912345678".isValidChileanPhone() shouldBe true
    }

    "isValidChileanPhone debe validar número sin código país" {
        "912345678".isValidChileanPhone() shouldBe true
    }

    "isValidChileanPhone debe rechazar número sin 9 inicial" {
        "812345678".isValidChileanPhone() shouldBe false
    }

    "isValidChileanPhone debe rechazar número con menos dígitos" {
        "9123456".isValidChileanPhone() shouldBe false
    }

    "truncate debe cortar string largo" {
        "Hola mundo".truncate(7) shouldBe "Hola mu..."
    }

    "truncate no debe cortar string corto" {
        "Hola".truncate(10) shouldBe "Hola"
    }

    "truncate debe manejar longitud exacta" {
        "Hola".truncate(4) shouldBe "Hola"
    }

    "wordCount debe contar palabras correctamente" {
        "hola mundo".wordCount() shouldBe 2
    }

    "wordCount debe manejar una palabra" {
        "hola".wordCount() shouldBe 1
    }

    "wordCount debe manejar múltiples espacios" {
        "hola   mundo".wordCount() shouldBe 2
    }

    "wordCount debe retornar 0 para string vacío" {
        "".wordCount() shouldBe 0
    }


    "reverseString debe invertir string" {
        "hola".reverseString() shouldBe "aloh"
    }

    "reverseString debe manejar string vacío" {
        "".reverseString() shouldBe ""
    }

    "reverseString debe manejar palíndromo" {
        "oso".reverseString() shouldBe "oso"
    }


    "isPalindrome debe detectar palíndromo simple" {
        "oso".isPalindrome() shouldBe true
    }

    "isPalindrome debe detectar palíndromo con espacios" {
        "anita lava la tina".isPalindrome() shouldBe true
    }

    "isPalindrome debe rechazar no palíndromo" {
        "hola".isPalindrome() shouldBe false
    }

    "isPalindrome debe ignorar mayúsculas" {
        "Oso".isPalindrome() shouldBe true
    }

    "toSnakeCase debe convertir espacios a guiones bajos" {
        "Hola Mundo".toSnakeCase() shouldBe "hola_mundo"
    }

    "toSnakeCase debe convertir a minúsculas" {
        "HOLA".toSnakeCase() shouldBe "hola"
    }


    "toKebabCase debe convertir espacios a guiones" {
        "Hola Mundo".toKebabCase() shouldBe "hola-mundo"
    }

    "toKebabCase debe convertir a minúsculas" {
        "HOLA".toKebabCase() shouldBe "hola"
    }

    "removeAccents debe eliminar tildes" {
        "José García".removeAccents() shouldBe "Jose Garcia"
    }

    "removeAccents debe eliminar ñ" {
        "niño".removeAccents() shouldBe "nino"
    }

    "removeAccents debe manejar texto sin acentos" {
        "hola".removeAccents() shouldBe "hola"
    }


    "containsProfanity debe detectar palabra prohibida" {
        "texto malo".containsProfanity(listOf("malo")) shouldBe true
    }

    "containsProfanity debe retornar false sin palabras prohibidas" {
        "texto bueno".containsProfanity(listOf("malo")) shouldBe false
    }

    "containsProfanity debe ignorar mayúsculas" {
        "TEXTO MALO".containsProfanity(listOf("malo")) shouldBe true
    }


    "extractNumbers debe extraer solo números" {
        "abc123def456".extractNumbers() shouldBe "123456"
    }

    "extractNumbers debe retornar vacío si no hay números" {
        "abcdef".extractNumbers() shouldBe ""
    }


    "extractLetters debe extraer solo letras" {
        "abc123def456".extractLetters() shouldBe "abcdef"
    }

    "extractLetters debe retornar vacío si no hay letras" {
        "123456".extractLetters() shouldBe ""
    }

    "countVowels debe contar vocales" {
        "hola".countVowels() shouldBe 2
    }

    "countVowels debe contar vocales con tilde" {
        "José".countVowels() shouldBe 2
    }

    "countVowels debe retornar 0 sin vocales" {
        "xyz".countVowels() shouldBe 0
    }

    "countConsonants debe contar consonantes" {
        "hola".countConsonants() shouldBe 2
    }

    "countConsonants debe retornar 0 sin consonantes" {
        "aaa".countConsonants() shouldBe 0
    }

    "hasMinLength debe retornar true si cumple mínimo" {
        "hola".hasMinLength(3) shouldBe true
    }

    "hasMinLength debe retornar false si no cumple" {
        "ho".hasMinLength(3) shouldBe false
    }

    "hasMinLength debe aceptar longitud exacta" {
        "hola".hasMinLength(4) shouldBe true
    }

    "hasMaxLength debe retornar true si cumple máximo" {
        "hola".hasMaxLength(5) shouldBe true
    }

    "hasMaxLength debe retornar false si excede" {
        "holaaaaa".hasMaxLength(5) shouldBe false
    }

    "hasMaxLength debe aceptar longitud exacta" {
        "hola".hasMaxLength(4) shouldBe true
    }

    "hasLengthInRange debe validar rango correcto" {
        "hola".hasLengthInRange(3, 5) shouldBe true
    }

    "hasLengthInRange debe rechazar fuera de rango" {
        "ho".hasLengthInRange(3, 5) shouldBe false
    }

    "toIntSafe debe convertir número válido" {
        "123".toIntSafe() shouldBe 123
    }

    "toIntSafe debe retornar null para inválido" {
        "abc".toIntSafe() shouldBe null
    }

    "toDoubleSafe debe convertir número válido" {
        "123.45".toDoubleSafe() shouldBe 123.45
    }

    "toDoubleSafe debe retornar null para inválido" {
        "abc".toDoubleSafe() shouldBe null
    }

    "repeatString debe repetir string N veces" {
        "a".repeatString(3) shouldBe "aaa"
    }

    "repeatString debe manejar 0 repeticiones" {
        "a".repeatString(0) shouldBe ""
    }

    "startsWithVowel debe detectar vocal inicial" {
        "oso".startsWithVowel() shouldBe true
    }

    "startsWithVowel debe rechazar consonante inicial" {
        "perro".startsWithVowel() shouldBe false
    }

    "startsWithVowel debe manejar string vacío" {
        "".startsWithVowel() shouldBe false
    }

    "endsWithVowel debe detectar vocal final" {
        "casa".endsWithVowel() shouldBe true
    }

    "endsWithVowel debe rechazar consonante final" {
        "perros".endsWithVowel() shouldBe false
    }

    "endsWithVowel debe manejar string vacío" {
        "".endsWithVowel() shouldBe false
    }


    "center debe centrar texto" {
        "a".center(5) shouldBe "  a  "
    }

    "center no debe modificar si ya es del ancho" {
        "hello".center(5) shouldBe "hello"
    }

    "center no debe modificar si es más largo" {
        "hello world".center(5) shouldBe "hello world"
    }
})