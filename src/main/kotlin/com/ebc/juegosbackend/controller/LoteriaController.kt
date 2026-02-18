package com.ebc.juegosbackend.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import com.ebc.juegosbackend.service.LoteriaService

@RestController
@RequestMapping("/loteria")
class LoteriaController(
    private val service: LoteriaService
) {

    @GetMapping
    fun generarNumeros(): List<Int> {
        return service.generarNumeros()
    }
}
