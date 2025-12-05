import javax.swing.JOptionPane;

public class UsoArraysll {
    
    public static void main(String[] args){
        /*
        String [] paises = new String[6];
        
        for(int i=0; i<6; i++){
            paises[i]= JOptionPane.showInputDialog("Introduce pais:");
        }
        
        for(String elemento:paises) System.out.println("Pais: " + elemento);*/
        int [] arraysAleatorios = new int[200];
        
        for(int i=0; i<arraysAleatorios.length; i++){
            arraysAleatorios[i]= (int)(Math.random()*100);
        }
        
        for(int elemento:arraysAleatorios) System.out.print(elemento + " ");
        
    }
    
}
