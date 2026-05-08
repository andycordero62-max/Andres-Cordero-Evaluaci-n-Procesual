package com.example.andrescordero.Servicios;

import org.springframework.stereotype.Service;

@Service
public class CalificacionesServices {
    private int[] notas = new int[10];
    private int contador = 0;

public String agregarNota(int valor) {
    if (valor < 1 || valor > 100) {
        return "Error papi la nota debe estar entre 1 y 100";
    }
    if (contador < 10) {
        notas[contador++] = valor;
        return "Nota " + valor + " agregada en estq posición " + (contador - 1);
    }
    return "Error papi el arreglo de 10 notas ya está lleno.";
}

    public int[] obtenerTodas() { return notas; }
    public double calcularPromedio() {
        int suma = 0;
        for (int n : notas) suma += n; 
        return suma / 10.0; 
    }

    public int obtenerMax() {
        int max = notas[0]; 
        for (int n : notas) if (n > max) max = n;
        return max;
    }

    public int obtenerMin() { 
        int min = notas[0]; 
        for (int n : notas) if (n < min) min = n;
        return min;
    }

}
