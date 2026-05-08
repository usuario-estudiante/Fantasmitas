package modelo;
import java.awt.Color;
public class pacMan extends Entidad{
    
    private int x = 0;
    private int y = 0;
    
    public pacMan(int fila, int columna, Color color, Laberinto laberinto) {
        super(fila, columna, color, laberinto);
    }
    
    public void setCoordenadas(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     *Mover
     */
    
    @Override
    public void mover() {
        int nuevaFila = fila + x;
        int nuevaColumna = columna + y;
        if(laberinto.esCamino( nuevaFila, nuevaColumna)){
            fila = nuevaFila;
            columna = nuevaColumna;
        }
    }
}
