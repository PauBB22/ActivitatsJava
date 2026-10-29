package condicionals;
import java.util.Scanner;
public class Maxmin {
    static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.print("A: ");
        int a = input.nextInt();
        System.out.print("B: ");
        int b = input.nextInt();

        if (a > b) {
            System.out.println("Max a: " + a);
        }
        else {
            System.out.println("Max B: " + b );
        }
    }
}
