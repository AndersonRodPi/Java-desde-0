package graficos;

import javax.swing.*;

import java.awt.*;

public class EscribiendoEnMarco {
    
    public static void main(String[] args){
        
        MarcoConTexto miMarco = new MarcoConTexto();
        
        miMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
    }
    
}

class MarcoConTexto extends JFrame{
    
    public MarcoConTexto(){
        setVisible(true);
        setSize(600, 500);
        setLocation(400, 200);
        setTitle("Primer Texto");
        Panel miPanel = new Panel();
        add(miPanel);
        
    }
}

class Panel extends JPanel{
    
    public void paintComponent(Graphics g){
        
        super.paintComponent(g); //le estamos diciendo que haga la funcion que hace el método painComponent en la clase JPanel
        
        g.drawString("Estamos aprendiendo Swing", 100, 100);
     
    }
    
}