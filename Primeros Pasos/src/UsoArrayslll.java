
public class UsoArrayslll {
    
    public static void main(String[] args){
        //                   filas  columnas
     /*   int [][] matriz = new int[3][5];
        
        matriz[0][0] = 15;
        matriz[0][1] = 10;
        matriz[0][2] = 12;
        matriz[0][3] = 43;
        matriz[0][4] = 23;
        
        matriz[1][0] = 54;
        matriz[1][1] = 65;
        matriz[1][2] = 14;
        matriz[1][3] = 18;
        matriz[1][4] = 19;
        
        matriz[2][0] = 43;
        matriz[2][1] = 64;
        matriz[2][2] = 48;
        matriz[2][3] = 76;
        matriz[2][4] = 87;*/
        
        int [][] matriz ={
            {1,2,5,4,5},
            {1,2,4,6,5},
            {3,5,4,43,25},
        };
        /*
        for(int x=0; x<3; x++){
            
            for(int y=0; y<5; y++){
                System.out.print(matriz[x][y] + " ");
            }
            
            System.out.println();*/
        for(int [] fila:matriz){
            for(int columna:fila){
                System.out.print(columna + " ");
            }
            System.out.println();
        }
    }
    
}
