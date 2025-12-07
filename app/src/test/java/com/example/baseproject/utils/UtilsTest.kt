package com.example.baseproject.utils

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf

class UtilsTest : StringSpec({

    "validateProductName debe retornar Success para nombre válido" {
        val result = Validators.validateProductName("Shampoo para perros")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductName debe fallar con nombre nulo" {
        val result = Validators.validateProductName(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
        (result as ValidationResult.Error).message shouldBe "El nombre no puede estar vacío"

    }

    "validateProductName debe fallar con nombre vacío" {
        val result = Validators.validateProductName("")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductName debe fallar con nombre de 2 caracteres" {
        val result = Validators.validateProductName("AB")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductName debe aceptar nombre de 3 caracteres exactos" {
        val result = Validators.validateProductName("ABC")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductName debe fallar con nombre de 101 caracteres" {
        val result = Validators.validateProductName("A".repeat(101))
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductName debe aceptar nombre de 100 caracteres exactos" {
        val result = Validators.validateProductName("A".repeat(100))
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductName debe aceptar nombres con números" {
        val result = Validators.validateProductName("Producto 123")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductName debe aceptar nombres con guiones y puntos" {
        val result = Validators.validateProductName("Anti-pulgas Dr. Pet")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductName debe fallar con caracteres especiales inválidos" {
        val result = Validators.validateProductName("Producto@#$%")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductPrice debe retornar Success para precio válido" {
        val result = Validators.validateProductPrice(100.0)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductPrice debe fallar con precio nulo" {
        val result = Validators.validateProductPrice(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductPrice debe fallar con precio negativo" {
        val result = Validators.validateProductPrice(-10.0)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductPrice debe fallar con precio cero" {
        val result = Validators.validateProductPrice(0.0)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductPrice debe aceptar precio de 0.01" {
        val result = Validators.validateProductPrice(0.01)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductPrice debe fallar con precio mayor a 1 millón" {
        val result = Validators.validateProductPrice(1_000_001.0)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductPrice debe aceptar precio de 1 millón exacto" {
        val result = Validators.validateProductPrice(1_000_000.0)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductStock debe retornar Success para stock válido" {
        val result = Validators.validateProductStock(50)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductStock debe fallar con stock nulo" {
        val result = Validators.validateProductStock(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductStock debe fallar con stock negativo" {
        val result = Validators.validateProductStock(-1)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductStock debe aceptar stock de 0" {
        val result = Validators.validateProductStock(0)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductStock debe fallar con stock mayor a 10,000" {
        val result = Validators.validateProductStock(10_001)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductStock debe aceptar stock de 10,000 exacto" {
        val result = Validators.validateProductStock(10_000)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductDescription debe retornar Success para descripción válida" {
        val result = Validators.validateProductDescription("Esta es una descripción válida")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductDescription debe fallar con descripción nula" {
        val result = Validators.validateProductDescription(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductDescription debe fallar con descripción de 9 caracteres" {
        val result = Validators.validateProductDescription("123456789")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateProductDescription debe aceptar descripción de 10 caracteres" {
        val result = Validators.validateProductDescription("1234567890")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateProductDescription debe fallar con descripción de 501 caracteres" {
        val result = Validators.validateProductDescription("A".repeat(501))
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetName debe retornar Success para nombre válido" {
        val result = Validators.validateVetName("Dr. Juan Pérez")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetName debe fallar con nombre nulo" {
        val result = Validators.validateVetName(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetName debe fallar con 1 carácter" {
        val result = Validators.validateVetName("A")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetName debe aceptar 2 caracteres" {
        val result = Validators.validateVetName("AB")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetName debe fallar con números" {
        val result = Validators.validateVetName("Juan123")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetName debe aceptar tildes" {
        val result = Validators.validateVetName("José García")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetName debe aceptar letra ñ" {
        val result = Validators.validateVetName("Muñoz")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetAddress debe retornar Success para dirección válida" {
        val result = Validators.validateVetAddress("Calle 123 #45-67")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetAddress debe fallar con dirección nula" {
        val result = Validators.validateVetAddress(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetAddress debe fallar con 4 caracteres" {
        val result = Validators.validateVetAddress("ABCD")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetAddress debe aceptar 5 caracteres" {
        val result = Validators.validateVetAddress("ABCDE")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetAddress debe fallar con 201 caracteres" {
        val result = Validators.validateVetAddress("A".repeat(201))
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetPhone debe retornar Success para teléfono válido de 8 dígitos" {
        val result = Validators.validateVetPhone("12345678")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetPhone debe retornar Success para teléfono con código país" {
        val result = Validators.validateVetPhone("+56912345678")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetPhone debe fallar con teléfono nulo" {
        val result = Validators.validateVetPhone(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetPhone debe fallar con 7 dígitos" {
        val result = Validators.validateVetPhone("1234567")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetPhone debe fallar con 16 dígitos" {
        val result = Validators.validateVetPhone("1234567890123456")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetPhone debe fallar con letras" {
        val result = Validators.validateVetPhone("123ABC789")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetEmail debe retornar Success para email válido" {
        val result = Validators.validateVetEmail("vet@example.com")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetEmail debe fallar con email nulo" {
        val result = Validators.validateVetEmail(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetEmail debe fallar sin @" {
        val result = Validators.validateVetEmail("vetexample.com")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetEmail debe fallar sin dominio" {
        val result = Validators.validateVetEmail("vet@")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetEmail debe aceptar email con guiones y puntos" {
        val result = Validators.validateVetEmail("dr.juan-perez@vet-clinic.com")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetSpecialty debe retornar Success para especialidad válida" {
        val result = Validators.validateVetSpecialty("Cirugía")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetSpecialty debe fallar con especialidad nula" {
        val result = Validators.validateVetSpecialty(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetSpecialty debe fallar con 2 caracteres" {
        val result = Validators.validateVetSpecialty("AB")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateVetSpecialty debe aceptar 3 caracteres" {
        val result = Validators.validateVetSpecialty("ABC")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateVetSpecialty debe fallar con 51 caracteres" {
        val result = Validators.validateVetSpecialty("A".repeat(51))
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    // RATING

    "validateReviewRating debe retornar Success para rating válido" {
        val result = Validators.validateReviewRating(3)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateReviewRating debe fallar con rating nulo" {
        val result = Validators.validateReviewRating(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateReviewRating debe fallar con rating 0" {
        val result = Validators.validateReviewRating(0)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateReviewRating debe aceptar rating 1" {
        val result = Validators.validateReviewRating(1)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateReviewRating debe aceptar rating 5" {
        val result = Validators.validateReviewRating(5)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateReviewRating debe fallar con rating 6" {
        val result = Validators.validateReviewRating(6)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    // COMMENT

    "validateReviewComment debe retornar Success para comentario válido" {
        val result = Validators.validateReviewComment("Excelente atención veterinaria")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateReviewComment debe fallar con comentario nulo" {
        val result = Validators.validateReviewComment(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateReviewComment debe fallar con 9 caracteres" {
        val result = Validators.validateReviewComment("123456789")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateReviewComment debe aceptar 10 caracteres" {
        val result = Validators.validateReviewComment("1234567890")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateReviewComment debe fallar con 501 caracteres" {
        val result = Validators.validateReviewComment("A".repeat(501))
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    // ID

    "validateId debe retornar Success para ID válido" {
        val result = Validators.validateId("abc123")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateId debe fallar con ID nulo" {
        val result = Validators.validateId(null)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateId debe fallar con 2 caracteres" {
        val result = Validators.validateId("AB")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateUrl debe retornar Success para URL con http" {
        val result = Validators.validateUrl("http://example.com")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateUrl debe retornar Success para URL con https" {
        val result = Validators.validateUrl("https://example.com")
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateUrl debe fallar sin protocolo" {
        val result = Validators.validateUrl("example.com")
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateDate debe retornar Success para timestamp válido" {
        val result = Validators.validateDate(System.currentTimeMillis())
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateDate debe fallar con timestamp negativo" {
        val result = Validators.validateDate(-1L)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateDiscount debe retornar Success para descuento válido" {
        val result = Validators.validateDiscount(25.0)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateDiscount debe fallar con descuento negativo" {
        val result = Validators.validateDiscount(-5.0)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateDiscount debe fallar con descuento mayor a 100" {
        val result = Validators.validateDiscount(101.0)
        result.shouldBeInstanceOf<ValidationResult.Error>()
    }

    "validateDiscount debe aceptar 0%" {
        val result = Validators.validateDiscount(0.0)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }

    "validateDiscount debe aceptar 100%" {
        val result = Validators.validateDiscount(100.0)
        result.shouldBeInstanceOf<ValidationResult.Success>()
    }
})
