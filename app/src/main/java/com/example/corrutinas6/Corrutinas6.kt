package com.example.corrutinas6

import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        while (isActive) {
            println("Notificación enviada")
            delay(1500)
        }
    }

    delay(6000)
    println("Usuario inactivo. Cancelando notificaciones...")
    job.cancelAndJoin()
    println("Notificaciones detenidas")
}