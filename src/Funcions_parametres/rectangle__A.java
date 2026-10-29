package Funcions_parametres;
//entre a l'examen
import java.util.Scanner;

public class rectangle__A {

    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       System.out.print ("A: " );
       int a = input.nextInt();
       System.out.print ("B: " );
       int b = input.nextInt();

       System.out.printf("L'area del rectangle és %d", areaRectangle(a, b));


    }

    public static int areaRectangle( int a,int b){
        return a*b;
    }

}
