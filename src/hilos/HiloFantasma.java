package hilos;

import modelo.Fantasma;
import modelo.busqueda.FantasmaBusqueda;

public class HiloFantasma extends Thread{
    
    private Fantasma fantasma;
    private FantasmaBusqueda fb;
    public HiloFantasma(Fantasma fantasma,FantasmaBusqueda fb) {
        this.fantasma = fantasma;
        this.fb=fb;
    }
    
    @Override
    public void run(){
       while(true){
           fantasma.mover();
           fb.mover(fantasma.getFila(), fantasma.getColumna());
           try{
               Thread.sleep(300);
           }catch(InterruptedException e){
               
           }
       } 
    }
}
