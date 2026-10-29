package bucles;
public class Imprimir_100a1 {
    static void main(String[] args) {
        //Act 15-Imprimr num de l'100 al 1
        //For
        for( int i=100; i >= 1; i = i-1){
         System.out.print(i + "," );
        }
        System.out.println();
        // While
        int i = 100;
        while( i >= 1 ){
            System.out.print(i + "," );
            i = i - 1;
        }
        System.out.println();
        //Do-while
        int j = 100;
        do{
            System.out.print(j + "," );
            j = j - 1;
        }while( j >= 1 );
    }
}