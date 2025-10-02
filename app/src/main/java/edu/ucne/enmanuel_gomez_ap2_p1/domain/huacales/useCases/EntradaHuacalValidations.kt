package edu.ucne.enmanuel_gomez_ap2_p1.domain.huacales.useCases

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

data class ValidationResult(
    val isValid: Boolean,
    val error: String? = null
)

fun validateNombreCliente(value: String): ValidationResult {
    value.trim().lowercase()
    if(value.isBlank()) return ValidationResult(false, "El nombre del cliente es obligatorio")
    if(value.length < 3) return ValidationResult(false, "Mínimo 3 caracteres")
    return ValidationResult(true)
}

fun validateCantidad(value: String): ValidationResult {
    value.trim()
    if (value.isBlank()) return ValidationResult(false, "La cantidad es obligatoria")
    val number = value.toIntOrNull() ?: return ValidationResult(false, "Debe ser número entero")
    if (number <= 0) return ValidationResult(false, "Debe ser mayor que 0")
    return ValidationResult(true)
}

fun validatePrecio(value: String): ValidationResult {
    value.trim()
    if (value.isBlank()) return ValidationResult(false, "El precio es obligatorio")
    val number = value.toDoubleOrNull() ?: return ValidationResult(false, "Debe ser un número decimal")
    if (number <= 0) return ValidationResult(false, "Debe ser mayor que 0")
    return ValidationResult(true)
}

fun validateFecha(value: String, pattern: String = "dd-MM-yyyy"): ValidationResult {
    val trimmed = value.trim()
    if (trimmed.isBlank()) {
        return ValidationResult(false, "La fecha es obligatoria")
    }

    val formatter = DateTimeFormatter.ofPattern(pattern)
    val fecha = try {
        LocalDate.parse(trimmed, formatter)
    } catch (e: DateTimeParseException) {
        return ValidationResult(false, "Formato de fecha inválido (usar $pattern)")
    }

    // Ejemplo: validar que no sea fecha futura
    if (fecha.isAfter(LocalDate.now())) {
        return ValidationResult(false, "La fecha no puede ser futura")
    }

    return ValidationResult(true)
}
