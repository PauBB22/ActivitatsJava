package funcions_parametres;

import java.util.Scanner;

public class convencioTemperaturaK {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print ("C: " );
        float c = input.nextFloat();
        System.out.printf("La temperatura en ºF és de %f. ", celsius(c));
    }

    public static float celsius (float celsius){

        return celsius*9/5 +32;

    }
}
