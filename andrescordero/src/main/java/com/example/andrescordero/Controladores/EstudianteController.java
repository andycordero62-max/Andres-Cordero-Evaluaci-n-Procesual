package com.example.andrescordero.Controladores;

import com.example.andrescordero.Modelos.Estudiante;
import com.example.andrescordero.Servicios.EstudianteService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {
    private final EstudianteService service;

    public EstudianteController(EstudianteService service) { this.service = service; }

    @GetMapping("/agregar") 
    public String agregar(@RequestParam String nombre, @RequestParam int puntaje) {
        service.agregar(nombre, puntaje);
        return "Estudiante agregado.";
    }

    @GetMapping 
    public List<Estudiante> verTodos() { return service.listar(); }

    @GetMapping("/ordenados") 
    public List<Estudiante> verOrdenados() { return service.listarOrdenados(); }

    @GetMapping("/buscar/{nombre}") 
    public Estudiante buscar(@PathVariable String nombre) { return service.buscar(nombre); }
}
