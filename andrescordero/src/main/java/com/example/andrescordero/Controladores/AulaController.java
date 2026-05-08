package com.example.andrescordero.Controladores;

import com.example.andrescordero.Servicios.AulaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/aula")
public class AulaController {
    private final AulaService aulaService;

    public AulaController(AulaService aulaService) {
        this.aulaService = aulaService;
    }

    @GetMapping 
    public int[][] mostrarMatriz() { return aulaService.obtenerMatriz(); }

    @GetMapping("/ocupar")
    public String ocupar(@RequestParam int fila, @RequestParam int columna) {
        return aulaService.ocuparAsiento(fila, columna);
    }

    @GetMapping("/liberar") 
    public String liberar(@RequestParam int fila, @RequestParam int columna) {
        return aulaService.liberarAsiento(fila, columna);
    }

    @GetMapping("/ocupados") 
    public int totalOcupados() { return aulaService.contarOcupados(); }
}