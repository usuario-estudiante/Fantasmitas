package modelo;

import java.awt.Color;
import java.awt.Rectangle;
import java.util.Random;

public class Fantasma extends Entidad {

    private Random r = new Random();
    private PacMan pacman;
    
    Rectangle fantom = new Rectangle();
    
    public Fantasma(int fila, int columna, Color color, Laberinto laberinto, PacMan pacman) {
        super(fila, columna, color, laberinto);
        this.pacman = pacman;
    }

    @Override
    public void mover() {
        int filaB = fila;
        int columnaB = columna;
        
        //Este va hacia abajo
        while(true){
            filaB ++;
            break;
        }
        
        //ESte va hacia arriba
        while(true){
            filaB --;
            break;
        } 
        
        //Este va hacia la derecha
        while(true){
            columnaB ++;
            break;
        }   
        
        //ESte va hacia la izquierda
        while(true){
            columnaB--;
            break;
        }  
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }    
}
