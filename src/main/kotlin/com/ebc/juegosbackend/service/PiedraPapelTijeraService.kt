package com.ebc.juegosbackend.service

import org.springframework.stereotype.Service
import kotlin.random.Random

@Service
class PiedraPapelTijeraService {

    private val opciones = listOf("piedra", "papel", "tijera")

    fun jugar(eleccionUsuario: String): String {

        val eleccionComputadora = opciones.random()

        return when {
            eleccionUsuario == eleccionComputadora ->
                "Empate  Ambos eligieron $eleccionUsuario"

            eleccionUsuario == "piedra" && eleccionComputadora == "tijera" ->
                "Ganaste  La computadora eligió $eleccionComputadora"

            eleccionUsuario == "papel" && eleccionComputadora == "piedra" ->
                "Ganaste  La computadora eligió $eleccionComputadora"

            eleccionUsuario == "tijera" && eleccionComputadora == "papel" ->
                "Ganaste  La computadora eligió $eleccionComputadora"

            else ->
                "Perdiste La computadora eligió $eleccionComputadora"
        }
    }
}
