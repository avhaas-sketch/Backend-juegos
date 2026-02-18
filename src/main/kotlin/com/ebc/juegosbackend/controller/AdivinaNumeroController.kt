package com.ebc.juegosbackend.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.ebc.juegosbackend.service.AdivinaNumeroService

@RestController
@RequestMapping("/adivina")
class AdivinaNumeroController(
    private val service: AdivinaNumeroService
) {

    @GetMapping
    fun jugar(@RequestParam numero: Int): String {
        return service.verificarIntento(numero)
    }
}
