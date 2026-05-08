package ui;

import javax.swing.JFrame;
import panel.PanelJuego;

//Aqui es donde debemos hacer la interfaz con layouts 
public class VentanaJuego extends JFrame{
    public VentanaJuego(){
        setTitle("Fantasmitas");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        
        add(new PanelJuego());
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
