package poo;

import javax.swing.*;
import java.awt.event.*;
import javax.swing.Timer;
import java.awt.Toolkit;
import java.util.Date;

public class ClaseInternaLocal {
    
    public static void main(String[] args){
        
        Reloj2 miReloj = new Reloj2();
        
        miReloj.enMarcha(3000, true);
        
        JOptionPane.showMessageDialog(null, "Pulsa aceptar para terminar");
        
        System.exit(0);
        
    }
    
}

class Reloj2{
    
    public void enMarcha(int intervalo, final boolean sonido){
        
        class DameLaHora3 implements ActionListener{
        
            public void actionPerformed(ActionEvent evento){

                Date ahora = new Date();

                System.out.println("Te pongo la hora cada 3 sg: " + ahora);

                if(sonido){

                    Toolkit.getDefaultToolkit().beep();
                }
            }

        }
        
        ActionListener oyente = new DameLaHora3();
        
        Timer miTemporizador = new Timer(intervalo, oyente);
        
        miTemporizador.start();
    }
    
}