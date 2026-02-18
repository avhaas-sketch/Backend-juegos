package com.ebc.juegosbackend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
open class JuegosBackendApplication

fun main(args: Array<String>) {
    runApplication<JuegosBackendApplication>(*args)
}
