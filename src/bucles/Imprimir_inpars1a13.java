package bucles;
public class Imprimir_inpars1a13 {
    static void main(String[] args) {
        //Act 10-Imprimr num de l'1 al 13
        //For
        for( int i=1; i <=13; i = i+2){
         System.out.print(i + "," );
        }
        System.out.println();
        // While
        int i = 1;
        while( i <= 13 ){
            System.out.print(i + "," );
            i = i +2;
        }
        System.out.println();
        //Do-while
        int j = 1;
        do{
            System.out.print(j + "," );
            j = j + 2;
        }while( j <= 13 );
    }
}