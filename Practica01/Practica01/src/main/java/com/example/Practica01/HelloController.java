package com.example.Practica01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController{

    @GetMapping("/hello")
    public String obtenerBienvenida(){
        return "Bienvenid@ a mi sitio";
    }

    @GetMapping("/saludo")
    public String obtenerSaludoPersonalizado(@RequestParam String nombre) {
        return "Hola, " + nombre + ", Bienvenid@";
    }

    @PostMapping("/mensaje")
    public String recibirMensaje(@RequestParam String mensaje){
        return "El mensaje '" + mensaje + "' fue recibido con exito";
    }

}