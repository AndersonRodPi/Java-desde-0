
package graficos;

import java.awt.*;

import javax.swing.*;

import java.awt.event.*;

/**
 *
 * @author Ander
 */
public class Eventos_Ventana {
    
    public static void main(String[] args){
        
        MarcoVentana miMarco = new MarcoVentana();
        
        miMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        MarcoVentana miMarco2 = new MarcoVentana();
        
        miMarco2.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        miMarco.setTitle("Ventana 1");
        
        miMarco2.setTitle("Ventana 2");
        
        miMarco.setBounds(300, 300, 500, 350);
        
        miMarco2.setBounds(900, 300, 500, 350);
        
    }
    
}

class MarcoVentana extends JFrame{
    
    public MarcoVentana(){
        
        //setTitle("Eventos");
        
        //setBounds(300,300,500,350);
        
        setVisible(true);
        
        //M_Ventana oyente_ventana = new M_Ventana();
        //addWindowListener(oyente_ventana);
        addWindowListener(new M_Ventana());
       
    }
}

/*class M_Ventana implements WindowListener{ //implementa la interfaz WindowListener por lo tanto hay que sobreescribir todos sus métodos
    
    public void windowActivated(WindowEvent e){
        System.out.println("Ventana Activada");
    }
    
    public void windowClosed(WindowEvent e){
        System.out.println("La ventana ha sido cerrada");
    }
    
    public void windowClosing(WindowEvent e){
        System.out.println("Cerrando Ventana");
    }
    
    public void windowDeactivated(WindowEvent e){
        System.out.println("Ventana desactivada");
    }
    
    public void windowDeiconified(WindowEvent e){
        System.out.println("Ventana Restaurada");
    }
    
    public void windowIconified(WindowEvent e){
        System.out.println("Ventana minimizada");
    }
    
    public void windowOpened(WindowEvent e){
        System.out.println("Ventana abierta");
    }*/
class M_Ventana extends WindowAdapter{ //clase que implementa interfaces como WindowListener permitiendo sobreescribir solo los métodos que necesitamos
    
    public void windowIconified(WindowEvent e){
        System.out.println("Ventana minimizada");
    }
    
    
}