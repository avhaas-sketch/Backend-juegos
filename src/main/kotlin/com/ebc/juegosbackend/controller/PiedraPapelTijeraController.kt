package com.ebc.juegosbackend.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import com.ebc.juegosbackend.service.PiedraPapelTijeraService

@RestController
@RequestMapping("/piedra")
class PiedraPapelTijeraController(
    private val service: PiedraPapelTijeraService
) {

    @GetMapping
    fun jugar(@RequestParam eleccion: String): String {
        return service.jugar(eleccion.lowercase())
    }
}
