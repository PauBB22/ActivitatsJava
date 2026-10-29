package condicionals;
import java.util.Scanner;

public class Producte_AxB {
    static void main(String[] args) {
        //Act 10,producte de A*B
        Scanner input = new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b = input.nextInt();
        int p = 0;
        int i = 1;
        while( i <= a ){
           p = p + b;
           i = i + 1;
        }
        System.out.print("El producte és" +  p);
    }
}
