package graficos;

import java.awt.*; //para importar el paquete graphics
import javax.swing.*; //para importar clase JFrame
import java.awt.geom.*;

public class TrabajandoColores {
    
    public static void main(String[] args){
        
        MarcoConColor miMarco = new MarcoConColor();
        
        miMarco.setVisible(true);
        
        miMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    
}

class MarcoConColor extends JFrame{
    
    public MarcoConColor(){
        
        setTitle("Prueba de dibujo");
        
        setSize(400, 400);
        
        LaminaConColor miLamina = new LaminaConColor();
        
        add(miLamina);
        
        miLamina.setBackground(Color.PINK); //color del Jpanel
        miLamina.setBackground(SystemColor.window); //color de fondo que se aplica a las ventanas del sistema windows en este caso
        
       
    }
}

class LaminaConColor extends JPanel{
    
    public void paintComponent(Graphics g){
        
        super.paintComponent(g);
        
        //g.drawRect(50, 50, 200, 200);
        
        Graphics2D g2 = (Graphics2D) g;
        
        Rectangle2D rectangulo = new Rectangle2D.Double(100, 100, 200, 150);
        
        g2.setPaint(Color.blue);
        
        g2.draw(rectangulo); // para pintar solo el trazo de la figura
        
        g2.setPaint(Color.RED);
        
        g2.fill(rectangulo); //pintar toda la figura
        
        Ellipse2D elipse = new Ellipse2D.Double();
        
        //g2.setPaint(new Color(109, 172, 59)); //.darker() para que sea un poco más oscuro y .brighter() para más claridad
        
        Color miColor = new Color(125, 199, 200); // instanciar el color para utilizarlo después
        g2.setPaint(miColor);
        elipse.setFrame(rectangulo);
        
        g2.fill(elipse);
        
        
    }
}