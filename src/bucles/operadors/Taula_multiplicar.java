package bucles.operadors;
import java.util.Scanner;
public class Taula_multiplicar {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n = input.nextInt();
        for ( int i = 1; i <= 10; i++) {  //  i++ = i+1
            System.out.println(n + "x" + i + "=" + n * i);
        }
    }
}