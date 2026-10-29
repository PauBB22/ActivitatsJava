package Recursius;

import java.util.Scanner;

public class fibonacci {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("F: ");
        int f = input.nextInt();
    System.out.printf("Fibonacci de %d és %d.",f, ForumlaFibo(f));
    }

    public static int ForumlaFibo(int f){
        if (f==0 || f==1){
            return 1;
        }
        else {
            return ForumlaFibo(f-2) + ForumlaFibo(f-1);
        }
    }
}