package graficos;

import java.awt.*; //para importar el paquete graphics
import java.io.*;
import javax.imageio.*;
import javax.swing.*; //para importar clase JFrame

public class PruebaImagenes {
    
    public static void main(String[] args){
        
        MarcoConImagenes miMarco = new MarcoConImagenes();
        
        miMarco.setVisible(true);
        
        miMarco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    
}

class MarcoConImagenes extends JFrame{
    
    public MarcoConImagenes(){
        
        setTitle("Prueba con Imagenes");
        
        setBounds(750,300,300,200);
        
        LaminaConImagenes miLamina = new LaminaConImagenes();
        
        add(miLamina);
        
       
    }
}

class LaminaConImagenes extends JPanel{
    
    public void paintComponent(Graphics g){
        
        super.paintComponent(g);
        
        //File miImagen = new File("src/graficos/dragon.png");
        
        try{
            imagen = ImageIO.read(new File("src/graficos/dragon.png")); //miImagen
        } catch(IOException e){
            System.out.println("Imagen no encontrada");
        }
        // Nombre de imagen,posicion en x, posicion en y, ancho deseado de la img, alto deseado de la img,este parametro no importa para esta ocasión
        g.drawImage(imagen, 0, 0, 15, 15, null);
        
        for(int i=0; i<300; i++){
            
            for(int j=0; j<200; j++){
                g.copyArea(0, 0, 15, 15, 15*i, 15*j);
            }
        }
    }
    
    private Image imagen;
}