package modelo;
import java.awt.Color;
import java.awt.Graphics;

public class Laberinto {
    private final int sizeCelda = 40;
    
    private final int[][] mapa = {
            {1,1,1,1,1,1,1,1,1,1},
            {1,0,0,0,0,0,0,0,0,1},
            {1,0,1,1,0,1,1,1,0,1},
            {1,0,0,1,0,0,0,1,0,1},
            {1,1,0,1,1,1,0,1,0,1},
            {1,0,0,0,0,0,0,0,0,1},
            {1,0,1,1,1,0,1,1,0,1},
            {1,0,0,0,0,0,0,1,0,1},
            {1,0,1,1,1,1,0,0,0,1},
            {1,1,1,1,1,1,1,1,1,1}
    };
    
    public boolean esCamino(int fila,int columna){
        if(fila < 0 ||fila >= mapa.length || columna < 0 || columna >= mapa.length){
            return false;
        }
        return mapa[fila][columna] == 0;
    }
    
    public void construirLaberinto(Graphics g){
        for(int fila = 0;fila<mapa.length;fila++){
            for(int columna = 0;columna<mapa[fila].length;columna++){
                if(mapa[fila][columna] == 1){
                    g.setColor(Color.DARK_GRAY);
                }
                if(mapa[fila][columna] == 0){
                    g.setColor(Color.BLACK);
                }
                
                g.fillRect(columna * sizeCelda, fila * sizeCelda, sizeCelda, sizeCelda);
            }
        }
    }
    
    public int getSizeCelda(){
        return this.sizeCelda;
    }
    public int getFila(){
        return mapa.length;
    }
    public int getColumna(){
        return mapa[0].length;
    }
}
