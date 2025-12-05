package poo;

import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;

public class UsoEmpleado {
    
    public static void main(String[] args){
        
        /*Empleado empleado1 = new Empleado("Paco Gomez", 85000, 1990, 12, 17);
        Empleado empleado2 = new Empleado("Ana Lopez", 95000, 1995, 06, 02);
        Empleado empleado3 = new Empleado("Maria Martin", 105000, 2002, 03, 15);
        
        empleado1.setSueldo(5);
        empleado2.setSueldo(5);
        empleado3.setSueldo(5);
        
        System.out.println("Nombre: " + empleado1.getNombre() + " Sueldo " + empleado1.getSueldo()
        + " Fecha de Alta: " + empleado1.getAltaContrato());*/
        
        Empleado[] misEmpleados = new Empleado[6];
        
        misEmpleados[0] = new Empleado("Paco Gomez", 85000, 1990, 12, 17);
        misEmpleados[1] = new Empleado("Ana Lopez", 95000, 1995, 06, 02);
        misEmpleados[2] = new Empleado("Maria Martin", 105000, 2002, 03, 15);
        misEmpleados[3] = new Empleado("Antonio Fernandez");
        Jefatura jefe_RRHH = new Jefatura("Juan", 55000, 2006, 9, 25);
        jefe_RRHH.estableceIncentivo(2570);
        misEmpleados[4] = jefe_RRHH; //Polimorfismo en acción. Principio de sustitución: podemos usar objetos de la sub clase
                                     //cuando el programa espere objetos de la super clase (un jefe es un empleado)
        misEmpleados[5] = new Jefatura("Maria", 95000, 1999, 5, 26);
        //Casting de objetos
        Jefatura jefa_finanzas = (Jefatura) misEmpleados[5];//convierte el objeto de tipo Empleado a tipo Jefatura
        jefa_finanzas.estableceIncentivo(55000);
        //Clase final: si colocamos final a una clase, esta ya no puede heredar a otra clase, osea que se rompe la cadena de herencia para la siguiente clase 
        //Metodo final: no se puede sobreescribir un metodo de una clase padre en una clase hija si el metodo está definido como final
        
        System.out.println(jefa_finanzas.tomarDecisiones("Dar mas dias de vacaciones a los empleados"));
        
        System.out.println("El Jefe " + jefa_finanzas.getNombre() + " tiene un bonus de: " +
                jefa_finanzas.estableceBonus(500));
        
        System.out.println(misEmpleados[3].getNombre() + " tiene un bonus de: " + misEmpleados[3].estableceBonus(200));
        
        // for(int i=0; i<3; i++) misEmpleados[i].setSueldo(5);
        //con for-each no se puede reemplazar el valor de un objeto ya creado
        for(Empleado e: misEmpleados) e.setSueldo(5); //for-each
        
        /*for(int i=0; i<3; i++){
            System.out.println("Nombre: " + misEmpleados[i].getNombre()
            + " Sueldo: " + misEmpleados[i].getSueldo() + " Fecha de alta: " + misEmpleados[i].getAltaContrato());
        }*/
        
        Arrays.sort(misEmpleados);//ordena los sueldos de los empleados de mayor a menor
        
        for(Empleado e: misEmpleados){ //for-each
            System.out.println("Nombre: " + e.getNombre() + " Sueldo: " + e.getSueldo() 
                    + " Fecha de alta: " + e.getAltaContrato());
        }
    }
    
}

class Empleado implements Comparable, Trabajadores{
    
    private String nombre;
    private double sueldo;
    private Date altaContrato;
    private int Id;
    private static int IdSiguiente=1; //variable compartida por los objetos osea que pertenece a la propia clase
    
    public Empleado(String nom, double sue, int agno, int mes, int dia){
        
        nombre=nom;
        sueldo=sue;
        GregorianCalendar calendario = new GregorianCalendar(agno, mes-1, dia);
        altaContrato = calendario.getTime();
        Id = IdSiguiente;
        IdSiguiente++;
    }
    
    public double estableceBonus(double gratificacion){
        return Trabajadores.bonus_base + gratificacion;
    }
    
    public Empleado(String nombre){
        
        this(nombre,30000, 2000, 01, 01);//llama al constructor que coincide con el numero de parámetros, y almacena los valores en el otro constructor
    }

    public String getNombre() { //dameNombre
        return nombre + " Id: " + Id;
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
    
    public int compareTo(Object miObjeto){ //metodo de la interfaz "Comparable" sobreescrito para comparar sueldos de empleados
        Empleado otroEmpleado =(Empleado) miObjeto;
        if(this.sueldo < otroEmpleado.sueldo){
            return -1;
        }
        if(this.sueldo > otroEmpleado.sueldo){
            return 1;
        }
        return 0;
    }
    
}

class Jefatura extends Empleado implements Jefes{
    
    private double incentivo;
    
    public Jefatura(String nom, double sue, int agno, int mes, int dia){
        super(nom, sue, agno, mes, dia);
        
    }
    
    public String tomarDecisiones(String desicion){
        return "Un miembro de la direccion ha tomado la decision de: " + desicion;
    }
    
    public double estableceBonus(double gratificacion){
        double prima = 2000;
        return Trabajadores.bonus_base + gratificacion + prima;
    }
    
    public void estableceIncentivo(double b){
        incentivo = b;
    }
    
    public double getSueldo(){ //sobreescribe el método de la clase Empleado (clase padre) con el método de la clase Jefatura (SOLO PARA ESTA CLASE)
        double sueldoJefe= super.getSueldo(); //almacena lo que devuelve el método de la clase padre
        return sueldoJefe + incentivo;
    }
}
