package poo;

public class Pruebas {
    
    public static void main(String[] args){
        
        Empleados trabajador1 = new Empleados("Paco");
        Empleados trabajador2 = new Empleados("Ana");
        trabajador1.setSeccion("RRHH");
        System.out.println(trabajador1.devuelveDatos());
        System.out.println(trabajador2.devuelveDatos());
        
        System.out.println(Empleados.dameIdSiguiente());
                    
    }
    
}

class Empleados{
    public Empleados(String nom){
        nombre=nom;
        seccion="Administracion";
        Id = IdSiguiente;
        IdSiguiente++;
    }
    
    private final String nombre;
    private String seccion;
    private int Id;
    private static int IdSiguiente=1; //variable compartida por los objetos osea que pertenece a la propia clase

    public String devuelveDatos() {
        return "El nombre es: " + nombre + " la seccion es " + seccion + " y el Id = " + Id;
    }
    
    public static String dameIdSiguiente(){
        return "El Idsiguiente es: " + IdSiguiente;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }
    
    
    
}
