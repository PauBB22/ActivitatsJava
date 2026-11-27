package TresEnRatlla;

import java.util.Scanner;

public class tresImportant {

    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] Noms= new String[2];
        for( int i=0; i< Noms.length; i++){
            System.out.println("Noms 1r" +(i+1) + ":");
            Noms[i] = input.next();
        }

    }
}
