import java.util.Scanner;
        
        
public class EntradaDatos {
    public static void main(String[] args){
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Introduce tu nombre, por favor: ");
        
        String nombreUsuario = entrada.nextLine();
        
        System.out.println("Introduce tu edad, por favor: ");
        
        int edad = entrada.nextInt();
        
        System.out.println("Hola "+ nombreUsuario + " Tienes " + edad + " años");
        //Codigo para cerrar el scanner, aunque en netbeans no se considera tan recomendado
        entrada.close();
        
    }
     
}

//ejemplo de cómo usar try-with-resources con un Scanner en Java, pero sin usar 
//System.in, ya que no es recomendable cerrar System.in

/*
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeerArchivo {
    public static void main(String[] args) {
        File archivo = new File("datos.txt");

        try (Scanner sc = new Scanner(archivo)) {
            while (sc.hasNextLine()) {
                String linea = sc.nextLine();
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + e.getMessage());
        }
    }
}
*/