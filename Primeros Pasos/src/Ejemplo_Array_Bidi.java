
public class Ejemplo_Array_Bidi {
    
    public static void main(String[] args){
        
        double acumulado;
        double interes = 0.10;
        
        double [][] saldo = new double[6][5];
        
        for(int x=0; x<6; x++){
            saldo[x][0] = 10000;
            acumulado = 10000;
            
            for(int y=1; y<5; y++){
                acumulado = acumulado + (acumulado*interes);
                saldo[x][y] = acumulado;
            }
            interes = interes + 0.01;
        }
        
        for(int x=0; x<6; x++){
            
            for(int y=0; y<5; y++){
                System.out.printf("%1.2f", saldo[x][y]);
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    
}
