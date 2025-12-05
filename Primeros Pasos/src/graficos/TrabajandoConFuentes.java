
package graficos;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Ander
 */
public class TrabajandoConFuentes {
    
    public static void main(String[] args){
        
        MarcoConFuentes miMarco = new MarcoConFuentes();
        
        miMarco.setVisible(true);
        
        miMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    
}

class MarcoConFuentes extends JFrame{
    
    public MarcoConFuentes(){
        
        setTitle("Prueba de dibujo");
        
        setSize(400, 400);
        
        LaminaFuentes miLamina = new LaminaFuentes();
        
        add(miLamina);
        
        miLamina.setForeground(Color.BLUE);
       
    }
}

class LaminaFuentes extends JPanel{
    
    public void paintComponent(Graphics g){
        
        super.paintComponent(g);
        
        Graphics2D g2 = (Graphics2D) g;
                               //Tipo_fuente, en negrilla o cursiva u otra, tamaño
        Font miFuente = new Font("Courier", Font.BOLD, 26);
        
        g2.setFont(miFuente);
        
        //g2.setColor(Color.blue);
        
        g2.drawString("Juan", 100, 100);
        
        g2.setFont(new Font("Arial", Font.ITALIC, 24));
        
        //g2.setColor(new Color(128, 90, 50).brighter());
        
        g2.drawString("Curso de Java", 100, 200);
        
    }
}