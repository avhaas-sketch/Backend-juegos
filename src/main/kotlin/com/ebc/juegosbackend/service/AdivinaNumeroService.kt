package com.ebc.juegosbackend.service

import org.springframework.stereotype.Service
import kotlin.random.Random

@Service
class AdivinaNumeroService {

    private val numeroSecreto = Random.nextInt(1, 10)

    fun verificarIntento(intent: Int): String {

        return when {
            intent == numeroSecreto ->
                " ¡Correcto! Adivinaste el número."

            intent < numeroSecreto ->
                "El número es mayor ️"

            else ->
                "El número es menor ⬇"
        }
    }
}
