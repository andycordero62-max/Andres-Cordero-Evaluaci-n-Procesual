package com.example.andrescordero.Servicios;

import org.springframework.stereotype.Service;

@Service
public class AulaService {

    private int[][] asientos = new int[5][5];

    public int[][] obtenerMatriz() {
        return asientos;
    }

    public String ocuparAsiento(int fila, int columna) {
        if (validarIndices(fila, columna)) {
            asientos[fila][columna] = 1;
            return "Asiento [" + fila + "][" + columna + "] ocupado guapetón.";
        }
        return "Índices fuera de rango guapetón.";
    }

    public String liberarAsiento(int fila, int columna) {
        if (validarIndices(fila, columna)) {
            asientos[fila][columna] = 0;
            return "Asiento [" + fila + "][" + columna + "] liberado guapetón.";
        }
        return "Índices fuera de rango guapetón.";
    }

    public int contarOcupados() {
        int contador = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (asientos[i][j] == 1) contador++;
            }
        }
        return contador;
    }

    private boolean validarIndices(int f, int c) {
        return f >= 0 && f < 5 && c >= 0 && c < 5;
    }
    
}
