
import java.util.Scanner;
import javax.swing.JOptionPane;


public class JuegoAleatorio {
    
     public static void main(String[] args){
         
        int numAleatorio = (int)(Math.random()*100)+1;
        
        Scanner entrada = new Scanner(System.in);
        
        int intentos = 0;
        
        int numeroUsuario = 0;
        
        while(numAleatorio != numeroUsuario){
            intentos ++;
            System.out.println("Introduce un numero entre 1 y 100: ");
            numeroUsuario = entrada.nextInt();
            //numeroUsuario = Integer.parseInt(JOptionPane.showInputDialog("Introduce un numero entre 1 y 100"));
            //if(numAleatorio > numeroUsuario) JOptionPane.showMessageDialog(null, "Mas alto");
            if(numAleatorio > numeroUsuario) System.out.println("Mas alto");
            if(numAleatorio < numeroUsuario) System.out.println("Mas bajo");
            //else if(numAleatorio < numeroUsuario) JOptionPane.showMessageDialog(null, "Mas bajo");
        }
        
        //JOptionPane.showMessageDialog(null, "Correcto, lo haz adivinado en " +intentos+ " intentos");
        System.out.println("Correcto, lo haz adivinado en " + intentos + " intentos");
                    
    }
     
}
