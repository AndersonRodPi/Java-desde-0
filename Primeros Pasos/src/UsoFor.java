
import javax.swing.JOptionPane;


public class UsoFor {
    
    public static void main(String[] args){
        
        String mail = JOptionPane.showInputDialog("Introduce email: ");
        
        boolean arroba = false;
        
        for(int i=0; i<mail.length(); i++){
            if(mail.charAt(i) == '@') arroba = true;
        }
        if(arroba) System.out.println("Email correcto :)");
        else System.out.println("Email incorrecto!!");
                    
    }
    
}
