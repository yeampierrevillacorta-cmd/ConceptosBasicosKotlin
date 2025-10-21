package com.example.conceptoskotlin

fun main() {
    val child = 5
    val adult = 28
    val senior = 87

    val isMonday = true

    println("The movie ticket price for a person aged $child is \$${ticketPrice(child, isMonday)}.")
    println("The movie ticket price for a person aged $adult is \$${ticketPrice(adult, isMonday)}.")
    println("The movie ticket price for a person aged $senior is \$${ticketPrice(senior, isMonday)}.")
}

fun ticketPrice(age: Int, isMonday: Boolean): Int {

    return when(age) {
        // Rango 1: 0 a 12 años
        in 0..12 -> 15
        // Rango 2: 13 a 60 años
        in 13..60 -> if (isMonday) 25 else 30 // Un if anidado
        // Rango 3: 61 a 100 años
        in 61..100 -> 20
        // Cualquier otro caso (ej. -1 o 101)
        else -> -1
    }
}