package modelo;

import java.awt.Color;
import java.util.Random;

public class Fantasma extends Entidad {

    private Random r = new Random();

    public Fantasma(int fila, int columna, Color color, Laberinto laberinto) {
        super(fila, columna, color, laberinto);
    }

    @Override
    public void mover() {
        int direccion = r.nextInt(4);

        int nuevaFila = fila;
        int nuevaColumna = columna;

        switch (direccion) {
            case 0 -> {
                nuevaFila--;
                break;
            }
            case 1 -> {
                nuevaFila++;
                break;
            }
            case 2 -> {
                nuevaColumna--;
                break;
            }
            case 3 -> {
                nuevaColumna++;
                break;
            }
        }
        if (laberinto.esCamino(nuevaFila, nuevaColumna)) {
            fila = nuevaFila;
            columna = nuevaColumna;
        }
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }    
}
