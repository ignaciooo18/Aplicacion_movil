package com.example.baseproject.model

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.shouldNotBe
import io.kotest.matchers.doubles.shouldBeGreaterThan
import io.kotest.matchers.doubles.shouldBeLessThan
import io.kotest.matchers.ints.shouldBeGreaterThan
import io.kotest.matchers.ints.shouldBeGreaterThanOrEqual

class VeterinarioTest : StringSpec({

    "Veterinario con constructor por defecto debe tener id vacío" {
        val vet = Veterinario()
        vet.id shouldBe ""
    }

    "Veterinario con constructor por defecto debe tener nombre vacío" {
        val vet = Veterinario()
        vet.nombre shouldBe ""
    }

    "Veterinario con constructor por defecto debe tener especialidad vacía" {
        val vet = Veterinario()
        vet.especialidad shouldBe ""
    }

    "Veterinario con constructor por defecto debe tener descripcion vacía" {
        val vet = Veterinario()
        vet.descripcion shouldBe ""
    }

    "Veterinario con constructor por defecto debe tener direccion vacía" {
        val vet = Veterinario()
        vet.direccion shouldBe ""
    }

    "Veterinario con constructor por defecto debe tener calificacion 0.0" {
        val vet = Veterinario()
        vet.calificacion shouldBe 0.0
    }

    "Veterinario con constructor por defecto debe tener totalResenas 0" {
        val vet = Veterinario()
        vet.totalResenas shouldBe 0
    }

    "Veterinario con constructor por defecto debe tener imagenUrl vacía" {
        val vet = Veterinario()
        vet.imagenUrl shouldBe ""
    }


    "Veterinario debe asignar id correctamente" {
        val vet = Veterinario(id = "vet123")
        vet.id shouldBe "vet123"
    }

    "Veterinario debe asignar nombre correctamente" {
        val vet = Veterinario(nombre = "Dr. Juan Pérez")
        vet.nombre shouldBe "Dr. Juan Pérez"
    }

    "Veterinario debe asignar especialidad correctamente" {
        val vet = Veterinario(especialidad = "Cirugía")
        vet.especialidad shouldBe "Cirugía"
    }

    "Veterinario debe asignar descripcion correctamente" {
        val vet = Veterinario(descripcion = "Especialista en animales pequeños")
        vet.descripcion shouldBe "Especialista en animales pequeños"
    }

    "Veterinario debe asignar direccion correctamente" {
        val vet = Veterinario(direccion = "Av. Libertador 123")
        vet.direccion shouldBe "Av. Libertador 123"
    }

    "Veterinario debe asignar calificacion correctamente" {
        val vet = Veterinario(calificacion = 4.5)
        vet.calificacion shouldBe 4.5
    }

    "Veterinario debe asignar totalResenas correctamente" {
        val vet = Veterinario(totalResenas = 150)
        vet.totalResenas shouldBe 150
    }

    "Veterinario debe asignar imagenUrl correctamente" {
        val vet = Veterinario(imagenUrl = "https://example.com/vet.jpg")
        vet.imagenUrl shouldBe "https://example.com/vet.jpg"
    }

    "Veterinario puede tener calificación mínima de 0.0" {
        val vet = Veterinario(calificacion = 0.0)
        vet.calificacion shouldBe 0.0
    }

    "Veterinario puede tener calificación máxima de 5.0" {
        val vet = Veterinario(calificacion = 5.0)
        vet.calificacion shouldBe 5.0
    }

    "Veterinario puede tener calificación con decimales" {
        val vet = Veterinario(calificacion = 4.7)
        vet.calificacion shouldBe 4.7
    }

    "Veterinario con calificación alta debe ser mayor a 4.0" {
        val vet = Veterinario(calificacion = 4.8)
        vet.calificacion shouldBeGreaterThan 4.0
    }

    "Veterinario sin reseñas debe tener calificación 0.0" {
        val vet = Veterinario(totalResenas = 0, calificacion = 0.0)
        vet.calificacion shouldBe 0.0
    }

    // ============ TESTS DE RESEÑAS ============

    "Veterinario puede tener 0 reseñas" {
        val vet = Veterinario(totalResenas = 0)
        vet.totalResenas shouldBe 0
    }

    "Veterinario puede tener múltiples reseñas" {
        val vet = Veterinario(totalResenas = 250)
        vet.totalResenas shouldBe 250
    }

    "Veterinario totalResenas debe ser no negativo" {
        val vet = Veterinario(totalResenas = 50)
        vet.totalResenas shouldBeGreaterThanOrEqual 0
    }

    "Veterinario con muchas reseñas debe tener totalResenas > 100" {
        val vet = Veterinario(totalResenas = 500)
        vet.totalResenas shouldBeGreaterThan 100
    }


    "Veterinario copy debe cambiar solo el id" {
        val original = Veterinario(id = "1", nombre = "Dr. Juan")
        val copia = original.copy(id = "2")
        copia.id shouldBe "2"
        copia.nombre shouldBe "Dr. Juan"
    }

    "Veterinario copy debe cambiar solo el nombre" {
        val original = Veterinario(nombre = "Dr. Juan")
        val copia = original.copy(nombre = "Dr. María")
        copia.nombre shouldBe "Dr. María"
    }

    "Veterinario copy debe cambiar solo la especialidad" {
        val original = Veterinario(especialidad = "Cirugía")
        val copia = original.copy(especialidad = "Dermatología")
        copia.especialidad shouldBe "Dermatología"
    }

    "Veterinario copy debe cambiar solo la calificación" {
        val original = Veterinario(calificacion = 4.0)
        val copia = original.copy(calificacion = 4.5)
        copia.calificacion shouldBe 4.5
    }

    "Veterinario copy debe cambiar solo totalResenas" {
        val original = Veterinario(totalResenas = 10)
        val copia = original.copy(totalResenas = 20)
        copia.totalResenas shouldBe 20
    }

    "Veterinario copy sin parámetros debe ser igual al original" {
        val original = Veterinario(id = "1", nombre = "Dr. Test")
        val copia = original.copy()
        copia shouldBe original
    }

    "Dos veterinarios con mismo contenido deben ser iguales" {
        val vet1 = Veterinario(id = "1", nombre = "Dr. Juan")
        val vet2 = Veterinario(id = "1", nombre = "Dr. Juan")
        vet1 shouldBe vet2
    }

    "Dos veterinarios con diferente id no deben ser iguales" {
        val vet1 = Veterinario(id = "1", nombre = "Dr. Juan")
        val vet2 = Veterinario(id = "2", nombre = "Dr. Juan")
        vet1 shouldNotBe vet2
    }

    "Dos veterinarios con diferente nombre no deben ser iguales" {
        val vet1 = Veterinario(nombre = "Dr. Juan")
        val vet2 = Veterinario(nombre = "Dr. María")
        vet1 shouldNotBe vet2
    }

    "Veterinario debe ser igual a sí mismo" {
        val vet = Veterinario(id = "1")
        vet shouldBe vet
    }

    "Dos veterinarios iguales deben tener mismo hashCode" {
        val vet1 = Veterinario(id = "1", nombre = "Dr. Test")
        val vet2 = Veterinario(id = "1", nombre = "Dr. Test")
        vet1.hashCode() shouldBe vet2.hashCode()
    }

    "Veterinario completo con todos los campos" {
        val vet = Veterinario(
            id = "vet001",
            nombre = "Dr. Carlos Rodríguez",
            especialidad = "Cirugía Veterinaria",
            descripcion = "20 años de experiencia en cirugías complejas",
            direccion = "Av. Principal 456, Santiago",
            calificacion = 4.8,
            totalResenas = 342,
            imagenUrl = "https://example.com/dr-carlos.jpg"
        )
        vet.id shouldBe "vet001"
        vet.nombre shouldBe "Dr. Carlos Rodríguez"
        vet.especialidad shouldBe "Cirugía Veterinaria"
        vet.calificacion shouldBe 4.8
        vet.totalResenas shouldBe 342
    }

    "Veterinario nuevo sin reseñas ni calificación" {
        val vet = Veterinario(
            id = "vet002",
            nombre = "Dra. Ana López",
            especialidad = "Medicina General",
            calificacion = 0.0,
            totalResenas = 0
        )
        vet.calificacion shouldBe 0.0
        vet.totalResenas shouldBe 0
    }

    "Veterinario puede tener nombre con títulos" {
        val vet = Veterinario(nombre = "Dr. Juan Pablo García Méndez")
        vet.nombre shouldBe "Dr. Juan Pablo García Méndez"
    }

    "Veterinario puede tener especialidad compuesta" {
        val vet = Veterinario(especialidad = "Cirugía y Traumatología")
        vet.especialidad shouldBe "Cirugía y Traumatología"
    }

    "Veterinario puede tener descripción larga" {
        val descripcion = "Veterinario con amplia experiencia en el tratamiento de " +
                "animales domésticos y exóticos. Especializado en cirugías de alta complejidad."
        val vet = Veterinario(descripcion = descripcion)
        vet.descripcion.length shouldBeGreaterThan 50
    }


    "Lista de veterinarios puede filtrarse por especialidad" {
        val vets = listOf(
            Veterinario(especialidad = "Cirugía"),
            Veterinario(especialidad = "Dermatología"),
            Veterinario(especialidad = "Cirugía")
        )
        val cirujanos = vets.filter { it.especialidad == "Cirugía" }
        cirujanos.size shouldBe 2
    }

    "Lista de veterinarios puede ordenarse por calificación descendente" {
        val vets = listOf(
            Veterinario(calificacion = 4.2),
            Veterinario(calificacion = 4.8),
            Veterinario(calificacion = 3.9)
        )
        val ordenados = vets.sortedByDescending { it.calificacion }
        ordenados[0].calificacion shouldBe 4.8
        ordenados[2].calificacion shouldBe 3.9
    }

    "Lista de veterinarios puede filtrar por calificación mínima" {
        val vets = listOf(
            Veterinario(calificacion = 4.5),
            Veterinario(calificacion = 3.8),
            Veterinario(calificacion = 4.9)
        )
        val altaCalificacion = vets.filter { it.calificacion >= 4.5 }
        altaCalificacion.size shouldBe 2
    }

    "Lista de veterinarios puede buscar por nombre" {
        val vets = listOf(
            Veterinario(nombre = "Dr. Juan"),
            Veterinario(nombre = "Dra. María"),
            Veterinario(nombre = "Dr. Pedro")
        )
        val encontrado = vets.find { it.nombre.contains("María") }
        encontrado?.nombre shouldBe "Dra. María"
    }

    "Lista de veterinarios puede contar por totalResenas > 100" {
        val vets = listOf(
            Veterinario(totalResenas = 50),
            Veterinario(totalResenas = 150),
            Veterinario(totalResenas = 200)
        )
        val populares = vets.count { it.totalResenas > 100 }
        populares shouldBe 2
    }
})