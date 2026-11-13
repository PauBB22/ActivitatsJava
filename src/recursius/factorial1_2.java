package recursius;

import java.util.Scanner;

public class factorial1_2 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("N: ");
        int n = input.nextInt();
        System.out.printf("El factorial recursiu de %d és %d.",n,factorialR(n));
    }
    public static int factorialR(int n){
        if (n==0){
            return 1;//cas base, sabem solució
        }
        else{
            return  n*factorial(n-1);//cas recursiu
        }
    }
    public static int factorial(int n) {
        int f = 1;
        while (n > 1) {
            f = f * n;
            System.out.println("F: "+f);
            n = n - 1;
        }
        return f;
    }

}