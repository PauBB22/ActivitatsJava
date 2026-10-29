package bucles.operadors;

import java.util.Scanner;

public class Aritmetica {
    static void main(String[] args) {
        Scanner input =  new Scanner(System.in);
        System.out.println("N: ");
        int n= input.nextInt();
        for( int i = 0; i<n; i++){
            System.out.println("X"+i+": " + (2*i-1));

        }
    }
}
