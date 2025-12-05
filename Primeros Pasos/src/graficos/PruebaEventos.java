
package graficos;

import java.awt.*;

import javax.swing.*;

import java.awt.event.*;

/**
 *
 * @author Ander
 */
public class PruebaEventos {
    
    public static void main(String[] args){
        
        MarcoBotones miMarco = new MarcoBotones();
        
        miMarco.setVisible(true);
        
        miMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    
}

class MarcoBotones extends JFrame{
    
    public MarcoBotones(){
        
        setTitle("Botones y eventos");
        
        setBounds(600,300,500,300);
        
        LaminaBotones miLamina = new LaminaBotones();
        
        add(miLamina);
        
       
    }
}

class LaminaBotones extends JPanel{
    
    JButton botonAzul = new JButton("Azul");
    
    JButton botonAmarillo = new JButton("Amarillo");
    
    JButton botonRojo = new JButton("Rojo");
    
    public LaminaBotones(){
        
        add(botonAzul);
        add(botonAmarillo);
        add(botonRojo);
        
        ColorFondo Amarillo = new ColorFondo(Color.yellow);
        ColorFondo Azul = new ColorFondo(Color.blue);
        ColorFondo Rojo = new ColorFondo(Color.red);
        
        botonAzul.addActionListener(Azul);  //this hace referencia a la clase (en este caso LaminaBotones)
        botonRojo.addActionListener(Rojo);
        botonAmarillo.addActionListener(Amarillo);
    }
    
    private class ColorFondo implements ActionListener{
        
        public ColorFondo(Color c){
            
            colorDeFondo = c;
        }
        
        public void actionPerformed(ActionEvent e){
            
            setBackground(colorDeFondo);
        }
        
        private Color colorDeFondo;
        
    } 
}
