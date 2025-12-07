package com.example.baseproject.utils

object Validators {


    fun validateProductName(name: String?): ValidationResult {
        return when {
            name.isNullOrBlank() -> ValidationResult.Error("El nombre no puede estar vacío")
            name.length < 3 -> ValidationResult.Error("El nombre debe tener al menos 3 caracteres")
            name.length > 100 -> ValidationResult.Error("El nombre no puede exceder 100 caracteres")
            !name.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ0-9\\s.-]+$")) ->
                ValidationResult.Error("El nombre contiene caracteres no válidos")
            else -> ValidationResult.Success
        }
    }

    fun validateProductPrice(price: Double?): ValidationResult {
        return when {
            price == null -> ValidationResult.Error("El precio no puede ser nulo")
            price < 0 -> ValidationResult.Error("El precio no puede ser negativo")
            price == 0.0 -> ValidationResult.Error("El precio debe ser mayor a 0")
            price > 1_000_000 -> ValidationResult.Error("El precio excede el límite permitido")
            else -> ValidationResult.Success
        }
    }

    fun validateProductStock(stock: Int?): ValidationResult {
        return when {
            stock == null -> ValidationResult.Error("El stock no puede ser nulo")
            stock < 0 -> ValidationResult.Error("El stock no puede ser negativo")
            stock > 10_000 -> ValidationResult.Error("El stock excede el límite permitido")
            else -> ValidationResult.Success
        }
    }

    fun validateProductDescription(description: String?): ValidationResult {
        return when {
            description.isNullOrBlank() -> ValidationResult.Error("La descripción no puede estar vacía")
            description.length < 10 -> ValidationResult.Error("La descripción debe tener al menos 10 caracteres")
            description.length > 500 -> ValidationResult.Error("La descripción no puede exceder 500 caracteres")
            else -> ValidationResult.Success
        }
    }


    fun validateVetName(name: String?): ValidationResult {
        return when {
            name.isNullOrBlank() -> ValidationResult.Error("El nombre no puede estar vacío")
            name.length < 2 -> ValidationResult.Error("El nombre debe tener al menos 2 caracteres")
            name.length > 100 -> ValidationResult.Error("El nombre no puede exceder 100 caracteres")
            // Acepta letras, tildes, ñ, espacios, puntos y guiones
            !name.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s.-]+$")) ->
                ValidationResult.Error("El nombre solo puede contener letras, espacios, puntos y guiones")
            else -> ValidationResult.Success
        }
    }



    fun validateVetAddress(address: String?): ValidationResult {
        return when {
            address.isNullOrBlank() -> ValidationResult.Error("La dirección no puede estar vacía")
            address.length < 5 -> ValidationResult.Error("La dirección debe tener al menos 5 caracteres")
            address.length > 200 -> ValidationResult.Error("La dirección no puede exceder 200 caracteres")
            else -> ValidationResult.Success
        }
    }

    fun validateVetPhone(phone: String?): ValidationResult {
        return when {
            phone.isNullOrBlank() -> ValidationResult.Error("El teléfono no puede estar vacío")
            !phone.matches(Regex("^\\+?[0-9]{8,15}$")) ->
                ValidationResult.Error("El teléfono debe tener entre 8 y 15 dígitos")
            else -> ValidationResult.Success
        }
    }

    fun validateVetEmail(email: String?): ValidationResult {
        return when {
            email.isNullOrBlank() -> ValidationResult.Error("El email no puede estar vacío")
            !email.matches(Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) ->
                ValidationResult.Error("El formato del email no es válido")
            else -> ValidationResult.Success
        }
    }

    fun validateVetSpecialty(specialty: String?): ValidationResult {
        return when {
            specialty.isNullOrBlank() -> ValidationResult.Error("La especialidad no puede estar vacía")
            specialty.length < 3 -> ValidationResult.Error("La especialidad debe tener al menos 3 caracteres")
            specialty.length > 50 -> ValidationResult.Error("La especialidad no puede exceder 50 caracteres")
            else -> ValidationResult.Success
        }
    }


    fun validateReviewRating(rating: Int?): ValidationResult {
        return when {
            rating == null -> ValidationResult.Error("La calificación no puede ser nula")
            rating < 1 -> ValidationResult.Error("La calificación mínima es 1")
            rating > 5 -> ValidationResult.Error("La calificación máxima es 5")
            else -> ValidationResult.Success
        }
    }

    fun validateReviewComment(comment: String?): ValidationResult {
        return when {
            comment.isNullOrBlank() -> ValidationResult.Error("El comentario no puede estar vacío")
            comment.length < 10 -> ValidationResult.Error("El comentario debe tener al menos 10 caracteres")
            comment.length > 500 -> ValidationResult.Error("El comentario no puede exceder 500 caracteres")
            else -> ValidationResult.Success
        }
    }


    fun validateId(id: String?): ValidationResult {
        return when {
            id.isNullOrBlank() -> ValidationResult.Error("El ID no puede estar vacío")
            id.length < 3 -> ValidationResult.Error("El ID debe tener al menos 3 caracteres")
            else -> ValidationResult.Success
        }
    }

    fun validateUrl(url: String?): ValidationResult {
        return when {
            url.isNullOrBlank() -> ValidationResult.Error("La URL no puede estar vacía")
            !url.matches(Regex("^https?://.*")) ->
                ValidationResult.Error("La URL debe comenzar con http:// o https://")
            else -> ValidationResult.Success
        }
    }

    fun validateDate(timestamp: Long?): ValidationResult {
        return when {
            timestamp == null -> ValidationResult.Error("La fecha no puede ser nula")
            timestamp < 0 -> ValidationResult.Error("La fecha no puede ser negativa")
            timestamp > System.currentTimeMillis() + 31536000000L -> // +1 año
                ValidationResult.Error("La fecha no puede estar muy en el futuro")
            else -> ValidationResult.Success
        }
    }

    fun validateDiscount(discount: Double?): ValidationResult {
        return when {
            discount == null -> ValidationResult.Error("El descuento no puede ser nulo")
            discount < 0 -> ValidationResult.Error("El descuento no puede ser negativo")
            discount > 100 -> ValidationResult.Error("El descuento no puede ser mayor a 100%")
            else -> ValidationResult.Success
        }
    }
}

sealed class ValidationResult {
    object Success : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}