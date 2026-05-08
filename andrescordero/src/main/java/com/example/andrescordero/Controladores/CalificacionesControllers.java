package com.example.andrescordero.Controladores;

import com.example.andrescordero.Servicios.CalificacionesServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notas")
public class CalificacionesControllers {

    @Autowired
    private CalificacionesServices service;

    @GetMapping("/agregar") 
    public String agregar(@RequestParam int valor) { 
        return service.agregarNota(valor); 
    }

    @GetMapping
    public int[] listar() { 
        return service.obtenerTodas(); 
    }

    @GetMapping("/promedio")
    public double promedio() { 
        return service.calcularPromedio(); 
    }

    @GetMapping("/max")
    public int maximo() { 
        return service.obtenerMax(); 
    }

    @GetMapping("/min")
    public int minimo() { 
        return service.obtenerMin(); 
    }
}