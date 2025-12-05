
package graficos;

import java.awt.*;

import javax.swing.*;

import java.awt.event.*;

/**
 *
 * @author Ander
 */
public class CambioEstado {
    
    public static void main(String[] args){
        
        MarcoEstado miMarco = new MarcoEstado();
        
        miMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
    }
    
}

class MarcoEstado extends JFrame{
    
    public MarcoEstado(){
        
        setTitle("Estado");
        
        setBounds(300,300,500,350);
        
        setVisible(true);
        
        CambiaEstado nuevoEstado = new CambiaEstado();
        
        addWindowStateListener(nuevoEstado);
        
       
    }
}

class CambiaEstado implements WindowStateListener{ 
    
    public void windowStateChanged(WindowEvent e){
        
        //System.out.println("La ventana ha cambiado de estado");
        
        //System.out.println(e.getNewState()); //Indica el numero de cambio de estado
        
        if(e.getNewState() == Frame.MAXIMIZED_BOTH){
            
            System.out.println("La ventana esta a pantalla completa");
        } else if(e.getNewState() == Frame.NORMAL){
            
            System.out.println("La ventana esta normal");
        } else if(e.getNewState() == Frame.ICONIFIED){
            
            System.out.println("La ventana esta minimizada");
        }
    }
    
    
}