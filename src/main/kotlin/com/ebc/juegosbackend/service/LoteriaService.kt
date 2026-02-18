package com.ebc.juegosbackend.service

import org.springframework.stereotype.Service
import kotlin.random.Random

@Service
class LoteriaService {

    fun generarNumeros(): List<Int> {
        return List(6) { Random.nextInt(1, 50) }
    }
}

