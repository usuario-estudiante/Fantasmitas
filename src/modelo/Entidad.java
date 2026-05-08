package modelo;

import java.awt.Color;
import java.awt.Graphics;

public abstract class Entidad {
    
    protected int fila;
    protected int columna;
    protected Color color;
    protected Laberinto laberinto;

    public Entidad(int fila, int columna, Color color, Laberinto laberinto) {
        this.fila = fila;
        this.columna = columna;
        this.color = color;
        this.laberinto = laberinto;
    }
    
    public abstract void mover();
    
    public void dibujar(Graphics g){
        int tam = laberinto.getSizeCelda();
        g.setColor(this.color);
        g.fillOval(columna*tam + 5, fila*tam + 5, tam-10, tam-10);
    }
}
