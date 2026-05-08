package com.example.andrescordero.Servicios;

import com.example.andrescordero.Modelos.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class EstudianteService {
    private Nodo cabeza = null;

    public void agregar(String nombre, int puntaje) {
        Estudiante nuevo = new Estudiante(nombre, puntaje);
        Nodo nuevoNodo = new Nodo(nuevo);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo temp = cabeza;
            while (temp.siguiente != null) temp = temp.siguiente;
            temp.siguiente = nuevoNodo;
        }
    }

    public List<Estudiante> listar() { 
        List<Estudiante> lista = new ArrayList<>();
        Nodo temp = cabeza;
        while (temp != null) {
            lista.add(temp.estudiante);
            temp = temp.siguiente;
        }
        return lista;
    }

    public List<Estudiante> listarOrdenados() {
        List<Estudiante> lista = listar();
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - i - 1; j++) {
                if (lista.get(j).puntaje < lista.get(j + 1).puntaje) {
                    Estudiante temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                }
            }
        }
        return lista;
    }

    public Estudiante buscar(String nombre) {
        Nodo temp = cabeza;
        while (temp != null) {
            if (temp.estudiante.nombre.equalsIgnoreCase(nombre)) return temp.estudiante;
            temp = temp.siguiente;
        }
        return null;
    }
}