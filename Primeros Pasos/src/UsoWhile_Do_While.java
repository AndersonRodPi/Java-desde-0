
import javax.swing.JOptionPane;


public class UsoWhile_Do_While {
    
     public static void main(String[] args){
        /*String clave = "Lunes";
        
        String pass = "";
        
        while(clave.equals(pass) == false){
            pass = JOptionPane.showInputDialog("Introduce contraseña");
            
            if(clave.equals(pass) == false) System.out.println("Contraseña invalida");
            
        }
        
        System.out.println("Acceso Correcto");*/
        String genero = "";
        
        do{
            
            genero = JOptionPane.showInputDialog("Introduce tu genero (H/M): ");
            
        }while(genero.equalsIgnoreCase("H") == false && genero.equalsIgnoreCase("m") == false);
         
        int altura = Integer.parseInt(JOptionPane.showInputDialog("Intruduce tu altura: "));
        
        int pesoIdeal = 0;
        
        if(genero.equalsIgnoreCase("h")) pesoIdeal = altura - 110;
        
        else if(genero.equalsIgnoreCase("M")) pesoIdeal = altura - 120;
        
         System.out.println("Tu peso ideal es " + pesoIdeal + " kg");
    }
     
}
