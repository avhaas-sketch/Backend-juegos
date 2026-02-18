package com.ebc.juegosbackend

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class SaludoController {

    @GetMapping("/hola")
    fun hola (): String {
        return "Backend funcionando "
    }
}
