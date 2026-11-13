package recursius;

import java.util.Scanner;

public class factorial {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n = input.nextInt();
        System.out.printf("El factorial de %d és %d.",n,factorial(n));
    }

    public static long factorial(int n) {
        long f = 1;
        while (n > 1) {
            f = f * n;
            System.out.println("F: "+f);
            n = n - 1;
        }
        return f;
    }//long = int però hi acaben més num

}