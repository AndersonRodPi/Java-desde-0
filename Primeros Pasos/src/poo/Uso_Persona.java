package poo;

import java.util.Date;
import java.util.GregorianCalendar;

public class Uso_Persona {
    
    public static void main(String[] args){
        
        Persona[] lasPersonas = new Persona[2];
        
        lasPersonas[0] = new Empleado2("Luis Conde", 50000, 2009, 02, 25);
        lasPersonas[1] = new Alumno("Ana Lopez", "Biologia");
        
        for(Persona p: lasPersonas){
            System.out.println(p.dameNombre() + ", " + p.dameDescripcion());
        }
        
    }
    
}

abstract class Persona{
    
    private String nombre;
    
    public Persona(String nom){
        nombre = nom;
    }
    
    public String dameNombre(){ //getter
        return nombre;
    }
    
    public abstract String dameDescripcion();
    
}

class Empleado2 extends Persona{
    
    private double sueldo;
    private Date altaContrato;
    private int Id;
    private static int IdSiguiente=1; //variable compartida por los objetos osea que pertenece a la propia clase
    
    public Empleado2(String nom, double sue, int agno, int mes, int dia){
        super(nom);
        sueldo=sue;
        GregorianCalendar calendario = new GregorianCalendar(agno, mes-1, dia);
        altaContrato = calendario.getTime();
        Id = IdSiguiente;
        IdSiguiente++;
    
    }
    
    public String dameDescripcion(){
        return "Este empleado tiene un Id= " + Id + " con un sueldo= " + sueldo;
    }

    public double getSueldo() { //dameSueldo
        return sueldo;
    }

    public Date getAltaContrato() { //dameFechaContrato
        return altaContrato;
    }
    
    public void setSueldo(double sueldo){   //subeSueldo
        double aumento = this.sueldo*(sueldo/100);
        this.sueldo+=aumento;
    }
     
}

class Alumno extends Persona{
    
    private String carrera;
    
    public Alumno(String nom, String car){
        super(nom);
        
        carrera=car;
        
        
    }
    
    public String dameDescripcion(){
        return "Este alumno esta estudiando la carrera de " + carrera;
    }
    
}