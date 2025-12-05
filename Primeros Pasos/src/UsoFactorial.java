
import java.math.BigInteger;
import javax.swing.JOptionPane;


public class UsoFactorial {
    
    public static void main(String[] args){
        
        //int resultado = 1;
        BigInteger resultado = BigInteger.ONE;
        
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Introduce un Numero: "));
        
        for(int i=numero; i>0; i--){
            resultado = resultado.multiply(BigInteger.valueOf(i));
            //resultado = resultado *i;
            //resultado *= i; //forma más resumida de hacerlo
        }
        
        System.out.println("El factorial de " + numero + " es: " + resultado);
    }
    
}
