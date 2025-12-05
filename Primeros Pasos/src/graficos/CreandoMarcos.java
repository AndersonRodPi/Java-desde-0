package graficos;

import java.awt.Frame;
import javax.swing.*;

public class CreandoMarcos {
    
    public static void main(String[] args){
        
        miMarco marco1 = new miMarco();
        
        marco1.setVisible(true); //para que sea visible la ventana
        
        marco1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //para que se cierre el programa al dar clic en la x
        
    }
    
}

class miMarco extends JFrame{
    
    public miMarco(){
        
        //setSize(500,300); //tamaño de la ventana (ancho, alto)
        //setLocation(500,300); // posicion de la ventana (x, y)
        setBounds(500, 300, 550, 250); //para darle tamaño y posición a la ventana (x, y, ancho, alto)
        setResizable(false); //falso para no permitir ajustar el tamaño de la ventana con el cursor
        //setExtendedState(Frame.MAXIMIZED_BOTH); //maximizar el tamaño de la ventana
        //setExtendedState(6); //maximiza el tamaño de la ventana ya que 6 es el valor de la constante MAZIMIZED_BOTH
        setTitle("Mi ventana"); // establece el titulo de la ventana
        
}
    
}
