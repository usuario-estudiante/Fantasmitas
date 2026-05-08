package panel;

import hilos.HiloFantasma;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;
import javax.swing.Timer;
import modelo.Laberinto;
import modelo.Fantasma;
import modelo.busqueda.FantasmaBusqueda;
import modelo.PacMan;

public class PanelJuego extends JPanel implements KeyListener {

    private Laberinto laberinto;
    private Fantasma[] fantasmas;
    private PacMan pacman;

    private Fantasma f1;
    private Fantasma f2;
    private Fantasma f3;
    
    private FantasmaBusqueda fb1;
    private FantasmaBusqueda fb2;
    private FantasmaBusqueda fb3;

    public PanelJuego() {
        initEntidades();
        setPreferredSize(new Dimension(laberinto.getColumna() * laberinto.getSizeCelda(), laberinto.getFila() * laberinto.getSizeCelda()));
        setFocusable(true);
        addKeyListener(this);
        repaintCronometer();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        laberinto.construirLaberinto(g);
        f1.dibujar(g);
        f2.dibujar(g);
        f3.dibujar(g);
        pacman.dibujar(g);
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();

        if (tecla == KeyEvent.VK_W) {
            pacman.setCoordenadas(-1, 0);
            pacman.mover();
        }
        if (tecla == KeyEvent.VK_S) {
            pacman.setCoordenadas(1, 0);
            pacman.mover();
        }
        if (tecla == KeyEvent.VK_A) {
            pacman.setCoordenadas(0, -1);
            pacman.mover();
        }
        if (tecla == KeyEvent.VK_D) {
            pacman.setCoordenadas(0, 1);
            pacman.mover();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    /**
     * Este metodo inicializa el laberinto y los fantasmas y los agrega a el
     * arreglo de fantasmas
     */
    private void initEntidades() {
        laberinto = new Laberinto();
        pacman = new PacMan(1, 1, Color.BLUE, laberinto);

        fantasmas = new Fantasma[3];

        f1 = new Fantasma(8, 8, Color.yellow, laberinto,pacman);
        f2 = new Fantasma(1, 8, Color.yellow, laberinto,pacman);
        f3 = new Fantasma(8, 1, Color.yellow, laberinto,pacman);
        
        fb1 = new FantasmaBusqueda();        
        fb2 = new FantasmaBusqueda();        
        fb3 = new FantasmaBusqueda(); 

        HiloFantasma h1 = new HiloFantasma(f1,fb1);
        HiloFantasma h2 = new HiloFantasma(f2,fb2);
        HiloFantasma h3 = new HiloFantasma(f3,fb3);

        h1.start();
        h2.start();
        h3.start();
    }
    private void repaintCronometer() {
        Timer timer = new Timer(16, e -> {
            repaint();
        });
        timer.start();
    }
}
