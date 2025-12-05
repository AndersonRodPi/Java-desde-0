
public class ManipulacionCadenas {
    /*String nombre = "Ana";
    public ManipulacionCadenas() {
        System.out.println("La ultima letra de mi nombre es: " 
                + nombre.charAt(nombre.length() - 1));}*/
   

    public static void main(String[] args) {
        //new ManipulacionCadenas(); // Crea una instancia y ejecuta el constructor
        String nombre = "Ana";
        System.out.println("La ultima letra de mi nombre es: " 
                + nombre.charAt(nombre.length() - 1));
        
        String alumno1="David";
        String alumno2="david";
        
        System.out.println(alumno1.equalsIgnoreCase(alumno2));
    }
}
