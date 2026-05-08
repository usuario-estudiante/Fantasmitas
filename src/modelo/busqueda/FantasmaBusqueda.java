package modelo.busqueda;

import java.awt.Color;
import modelo.Entidad;
import modelo.Fantasma;
import modelo.Laberinto;

public class FantasmaBusqueda {

    private Fantasma f;
    private Laberinto l;
    private int fila;
    private int columna;

    public FantasmaBusqueda() {
        this.l = l;
    }

    public void mover(int fila,int columna){
        this.fila = fila;
        this.columna = columna;
        int buenaFila; 
        int buenaColumna;
        
        
        //Mover hacia arriba
        while(true){
            fila --;
            if(l.esCamino(fila, columna)){
                break;
            }
        }
        
        //Mover hacia abajo
        while(true){
            fila ++;
            if(l.esCamino(fila, columna)){
                break;
            }
        }
        
        //Nos movemos hacia la derecha
        while(true){
            columna ++;
            if(l.esCamino(fila, columna)){
                break;
            }
        }
        
        //NOs movemos hacia la izquuerda
        while(true){
            columna --;
            if(l.esCamino(fila, columna)){
                break;
            }
        }
        
        
        
    }

    public int getFila() {
        return fila;
    }
    public int getColumna() {
        return columna;
    }
}
