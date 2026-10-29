package condicionals;
import java.util.Scanner;
public class Preu_entrades_cine {
    static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        int preu;
        System.out.print("Quantes entrades voleu? ");
        int num_entrades = input.nextInt();
        if (num_entrades < 5 ){
            System.out.println("Són 5 €");
            preu = 5;
        }
        else{
            if (num_entrades > 5 && num_entrades < 9 ) {
                System.out.print("El preu és de 4€");
                preu = 4;
            }
            else{
                System.out.print("El preu és de 3€");
                preu = 3;
            }
        }
        int total = num_entrades*preu;
        System.out.print("Total: " + total );
    }
}