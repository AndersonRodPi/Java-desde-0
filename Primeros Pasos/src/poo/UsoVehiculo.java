package poo;

public class UsoVehiculo {
    
    public static void main(String[] args){
        
        Coche miCoche1 = new Coche();
        miCoche1.setColor("Rojo");
        
        Furgoneta miFurgoneta1 = new Furgoneta(7, 580);
        miFurgoneta1.setColor("Azul");
        miFurgoneta1.setAsientosCuero("Si");
        miFurgoneta1.setClimatizador("Si");
        
        System.out.println(miCoche1.dimeDatosGenerales());
        
        System.out.println(miFurgoneta1.dimeDatosGenerales() + miFurgoneta1.dimeDatosFurgoneta());
        
        
                    
    }
}
