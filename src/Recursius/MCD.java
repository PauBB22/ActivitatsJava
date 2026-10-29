package Recursius;

import java.util.Scanner;

public class MCD {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("A: ");
        int a = input.nextInt();

        System.out.print("B: ");
        int b = input.nextInt();

        System.out.printf("El MCD de %d i %d és %d.%n", a, b,maxComuDivisor(a,b));
         System.out.printf("El MCD de %d i %d és %d.", a, b,maxComuDivisorR(a,b));
    }
    public static  int maxComuDivisor (int a, int b){
        int m = minim(a,b);
        while(a%m!=0 || b%m!=0){
            m--;
        }
        return m;
    }
    public static int minim ( int a, int b){
        return (a<b) ? a:b;
    }
    public static int maxim ( int a, int b){
        return (a>b) ? a:b;
    }
    public static int maxComuDivisorR (int a, int b){
        int MaxAB = maxim(a,b);
        int minAb = minim(a,b);
        int restaAB= MaxAB % minAb;
        if(restaAB==0){
            return minim(a,b);
        }
        else{
            return maxComuDivisorR(minAb,restaAB);

        }
    }

}